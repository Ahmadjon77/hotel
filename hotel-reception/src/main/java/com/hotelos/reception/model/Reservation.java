package com.hotelos.reception.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "guest_id")
    private Guest guest;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    private LocalDateTime actualCheckIn;

    private LocalDateTime actualCheckOut;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    private BigDecimal totalAmount;

    private Integer floorPreference;

    private Boolean nearElevator;

    private String keyCardCode;

    private LocalDateTime createdAt;
}