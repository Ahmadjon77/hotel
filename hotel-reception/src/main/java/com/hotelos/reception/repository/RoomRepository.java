package com.hotelos.reception.repository;

import com.hotelos.reception.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByStatusAndRoomType(RoomStatus status, RoomType roomType);

    List<Room> findByFloorAndStatusAndRoomType(Integer floor, RoomStatus status, RoomType roomType);

    Optional<Room> findByRoomNumber(Integer roomNumber);

    @Query("SELECT r FROM Room r WHERE r.status = 'CLEAN' AND r.roomType = :type ORDER BY r.lastCleanedAt ASC")
    List<Room> findCleanRoomsByTypeOrderByLastCleaned(@Param("type") RoomType type);

    @Query("SELECT r FROM Room r WHERE r.status = 'CLEAN' AND r.roomType = :type AND r.floor = :floor ORDER BY r.lastCleanedAt ASC")
    List<Room> findCleanRoomsByTypeAndFloor(@Param("type") RoomType type, @Param("floor") Integer floor);
}