package com.hotelos.roomservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {
    private Long menuItemId;
    private Integer quantity;
}