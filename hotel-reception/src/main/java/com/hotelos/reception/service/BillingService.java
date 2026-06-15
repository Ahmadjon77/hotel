package com.hotelos.reception.service;

import com.hotelos.reception.dto.BillingItemDto;
import com.hotelos.reception.dto.CheckOutResponse;
import com.hotelos.reception.model.Reservation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class BillingService {

    private static final BigDecimal LATE_CHECKOUT_FEE = new BigDecimal("50.00");
    private static final int STANDARD_CHECKOUT_HOUR = 12;

    public CheckOutResponse calculateBill(Reservation reservation) {
        List<BillingItemDto> items = new ArrayList<>();

        // 1. Tunlar soni
        LocalDate checkIn = reservation.getCheckInDate();
        LocalDate checkOut = LocalDate.now();
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights < 1) nights = 1;

        // 2. Xona narxi
        BigDecimal roomCharges = reservation.getRoom()
                .getPricePerNight()
                .multiply(BigDecimal.valueOf(nights));
        items.add(BillingItemDto.builder()
                .description("Room " + reservation.getRoom().getRoomNumber() + " x " + nights + " nights")
                .amount(roomCharges)
                .category("ROOM")
                .build());

        // 3. Kech checkout tekshiruvi
        BigDecimal extraCharges = BigDecimal.ZERO;
        int currentHour = java.time.LocalTime.now().getHour();
        if (currentHour > STANDARD_CHECKOUT_HOUR) {
            extraCharges = LATE_CHECKOUT_FEE;
            items.add(BillingItemDto.builder()
                    .description("Late checkout fee")
                    .amount(LATE_CHECKOUT_FEE)
                    .category("EXTRA")
                    .build());
        }

        BigDecimal total = roomCharges.add(extraCharges);

        return CheckOutResponse.builder()
                .guestName(reservation.getGuest().getFirstName() + " " + reservation.getGuest().getLastName())
                .roomNumber(reservation.getRoom().getRoomNumber())
                .checkInDate(checkIn.toString())
                .checkOutDate(checkOut.toString())
                .totalNights(nights)
                .roomCharges(roomCharges)
                .roomServiceCharges(BigDecimal.ZERO)
                .extraCharges(extraCharges)
                .totalAmount(total)
                .keyCardReturned("Please return key card to reception")
                .message("Thank you for staying at GrandStay Hotel!")
                .billingItems(items)
                .build();
    }
}