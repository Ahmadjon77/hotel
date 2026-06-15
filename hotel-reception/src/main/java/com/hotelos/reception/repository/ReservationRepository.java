package com.hotelos.reception.repository;

import com.hotelos.reception.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    Optional<Reservation> findByRoomAndStatus(Room room, ReservationStatus status);

    List<Reservation> findByGuestId(Long guestId);

    Optional<Reservation> findByKeyCardCode(String keyCardCode);

    List<Reservation> findByStatus(ReservationStatus status);
}