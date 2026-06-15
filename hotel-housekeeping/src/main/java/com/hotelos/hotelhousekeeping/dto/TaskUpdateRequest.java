package com.hotelos.hotelhousekeeping.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskUpdateRequest {

    private String assignedTo;
    private String notes;
}