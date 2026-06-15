package com.hotelos.reception.service;

import com.hotelos.reception.config.RabbitMQConfig;
import com.hotelos.reception.dto.*;
import com.hotelos.reception.events.RoomReleasedEvent;
import com.hotelos.reception.model.*;
import com.hotelos.reception.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReceptionService {

    private final RoomRepository roomRepository;
    private final GuestRepository guestRepository;
    private final ReservationRepository reservationRepository;
    private final RoomAssignmentService roomAssignmentService;
    private final BillingService billingService;
    private final RabbitTemplate rabbitTemplate;

    @Transactional
    public Reservation checkIn(CheckInRequest request) {
        // 1. Guest topamiz yoki yangi yaratamiz
        Guest guest = guestRepository.findByPassportNumber(request.getPassportNumber())
                .orElseGet(() -> createGuest(request));

        // 2. Xona tayinlaymiz
        Room room = roomAssignmentService
                .assignRoom(request.getRoomType(), request.getFloorPreference(), request.getNearElevator())
                .orElseThrow(() -> new RuntimeException("No rooms available for type: " + request.getRoomType()));

        // 3. Kalit karta kodi yaratamiz
        String keyCardCode = "KEY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // 4. Reservation yaratamiz
        Reservation reservation = Reservation.builder()
                .guest(guest)
                .room(room)
                .checkInDate(LocalDate.now())
                .checkOutDate(LocalDate.parse(request.getCheckOutDate()))
                .actualCheckIn(LocalDateTime.now())
                .status(ReservationStatus.CHECKED_IN)
                .floorPreference(request.getFloorPreference())
                .nearElevator(request.getNearElevator())
                .keyCardCode(keyCardCode)
                .createdAt(LocalDateTime.now())
                .build();

        // 5. Xona statusini OCCUPIED ga o'zgartirамiz
        room.setStatus(RoomStatus.OCCUPIED);
        roomRepository.save(room);

        // 6. Guest total stays ni oshiramiz
        guest.setTotalStays(guest.getTotalStays() == null ? 1 : guest.getTotalStays() + 1);
        guestRepository.save(guest);

        Reservation saved = reservationRepository.save(reservation);
        log.info("Check-in successful: Guest={}, Room={}, KeyCard={}",
                guest.getFirstName(), room.getRoomNumber(), keyCardCode);

        return saved;
    }

    @Transactional
    public CheckOutResponse checkOut(String keyCardCode) {
        // 1. Reservation topamiz
        Reservation reservation = reservationRepository.findByKeyCardCode(keyCardCode)
                .orElseThrow(() -> new RuntimeException("Invalid key card: " + keyCardCode));

        // 2. Hisob-kitob qilamiz
        CheckOutResponse response = billingService.calculateBill(reservation);

        // 3. Reservation statusini yangilaymiz
        reservation.setStatus(ReservationStatus.CHECKED_OUT);
        reservation.setActualCheckOut(LocalDateTime.now());
        reservation.setTotalAmount(response.getTotalAmount());
        reservationRepository.save(reservation);

        // 4. Xona statusini DIRTY ga o'zgartirамiz
        Room room = reservation.getRoom();
        room.setStatus(RoomStatus.DIRTY);
        roomRepository.save(room);

        // 5. RabbitMQ ga xabar yuboramiz
        RoomReleasedEvent event = RoomReleasedEvent.builder()
                .roomNumber(room.getRoomNumber())
                .reservationId(reservation.getId())
                .guestName(reservation.getGuest().getFirstName())
                .timestamp(LocalDateTime.now().toString())
                .build();

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                RabbitMQConfig.ROOM_RELEASED_QUEUE,
                event);

        log.info("Check-out successful: Room={}, Total={}",
                room.getRoomNumber(), response.getTotalAmount());

        return response;
    }

    private Guest createGuest(CheckInRequest request) {
        return guestRepository.save(Guest.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .passportNumber(request.getPassportNumber())
                .nationality(request.getNationality())
                .createdAt(LocalDateTime.now())
                .totalStays(0)
                .build());
    }
}