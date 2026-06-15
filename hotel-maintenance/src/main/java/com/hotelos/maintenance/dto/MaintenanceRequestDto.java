package com.hotelos.maintenance.dto;

import com.hotelos.maintenance.model.UrgencyLevel;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceRequestDto {

    private Integer roomNumber;
    private String muammoTavsifi;
    private UrgencyLevel shoshilinchlik;
}