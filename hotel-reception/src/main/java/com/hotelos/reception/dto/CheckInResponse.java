package com.hotelos.reception.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckInResponse {

    private Long reservationId;
    private String guestName;
    private Integer roomNumber;
    private Integer floor;
    private String roomType;
    private String keyCardCode;
    private String checkInDate;
    private String checkOutDate;
    private BigDecimal pricePerNight;
    private String message;
}