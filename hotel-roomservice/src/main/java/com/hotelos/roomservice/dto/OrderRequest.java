package com.hotelos.roomservice.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    private Integer roomNumber;
    private List<OrderItemRequest> items;
    private String specialNotes;
}