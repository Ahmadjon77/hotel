package com.hotelos.reception.controller;

import com.hotelos.reception.dto.*;
import com.hotelos.reception.model.*;
import com.hotelos.reception.repository.RoomRepository;
import com.hotelos.reception.service.ReceptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reception")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class ReceptionController {

    private final ReceptionService receptionService;
    private final RoomRepository roomRepository;

    @PostMapping("/checkin")
    public ResponseEntity<?> checkIn(@Valid @RequestBody CheckInRequest request) {
        try {
            Reservation reservation = receptionService.checkIn(request);
            return ResponseEntity.ok(CheckInResponse.builder()
                    .reservationId(reservation.getId())
                    .guestName(reservation.getGuest().getFirstName() + " " + reservation.getGuest().getLastName())
                    .roomNumber(reservation.getRoom().getRoomNumber())
                    .floor(reservation.getRoom().getFloor())
                    .roomType(reservation.getRoom().getRoomType().name())
                    .keyCardCode(reservation.getKeyCardCode())
                    .checkInDate(reservation.getCheckInDate().toString())
                    .checkOutDate(reservation.getCheckOutDate().toString())
                    .pricePerNight(reservation.getRoom().getPricePerNight())
                    .message("Welcome to GrandStay Hotel! Enjoy your stay.")
                    .build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ErrorResponse.builder()
                    .error(e.getMessage())
                    .code("CHECKIN_FAILED")
                    .build());
        }
    }

    @PostMapping("/checkout/{keyCardCode}")
    public ResponseEntity<?> checkOut(@PathVariable String keyCardCode) {
        try {
            CheckOutResponse response = receptionService.checkOut(keyCardCode);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(ErrorResponse.builder()
                    .error(e.getMessage())
                    .code("CHECKOUT_FAILED")
                    .build());
        }
    }

    @GetMapping("/rooms")
    public ResponseEntity<List<Room>> getAllRooms() {
        return ResponseEntity.ok(roomRepository.findAll());
    }

    @GetMapping("/rooms/available/{roomType}")
    public ResponseEntity<List<Room>> getAvailableRooms(@PathVariable RoomType roomType) {
        return ResponseEntity.ok(
                roomRepository.findByStatusAndRoomType(RoomStatus.CLEAN, roomType));
    }

    @PutMapping("/rooms/{roomNumber}/status")
    public ResponseEntity<?> updateRoomStatus(
            @PathVariable Integer roomNumber,
            @RequestParam String status) {
        try {
            Room room = roomRepository.findByRoomNumber(roomNumber)
                    .orElseThrow(() -> new RuntimeException("Xona topilmadi: " + roomNumber));
            room.setStatus(RoomStatus.valueOf(status));
            if (status.equals("CLEAN")) {
                room.setLastCleanedAt(java.time.LocalDateTime.now());
            }
            roomRepository.save(room);
            log.info("Xona {} statusi {} ga o'zgartirildi", roomNumber, status);
            return ResponseEntity.ok("OK");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Reception Service is running!");
    }
}
