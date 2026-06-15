package com.hotelos.reception.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillingItemDto {

    private String description;
    private BigDecimal amount;
    private String category;
}