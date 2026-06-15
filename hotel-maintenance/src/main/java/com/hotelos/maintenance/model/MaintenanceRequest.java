package com.hotelos.maintenance.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "maintenance_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer roomNumber;
    private Integer floor;
    private String muammoTavsifi;

    @Enumerated(EnumType.STRING)
    private UrgencyLevel shoshilinchlik;

    @Enumerated(EnumType.STRING)
    private MaintenanceStatus status;

    private String tayinlanganTexnik;
    private LocalDateTime yaratilganVaqt;
    private LocalDateTime boshlanganVaqt;
    private LocalDateTime tugallanganVaqt;
    private String yechimTavsifi;
}