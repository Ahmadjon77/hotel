package com.hotelos.reception.dto;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckOutResponse {

    private String guestName;
    private Integer roomNumber;
    private String checkInDate;
    private String checkOutDate;
    private Long totalNights;
    private BigDecimal roomCharges;
    private BigDecimal roomServiceCharges;
    private BigDecimal extraCharges;
    private BigDecimal totalAmount;
    private String keyCardReturned;
    private String message;
    private List<BillingItemDto> billingItems;
}