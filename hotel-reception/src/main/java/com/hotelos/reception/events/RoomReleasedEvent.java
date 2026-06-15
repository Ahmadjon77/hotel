package com.hotelos.reception.events;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomReleasedEvent {

    private Integer roomNumber;
    private Long reservationId;
    private String guestName;
    private String timestamp;
}