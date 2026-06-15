package com.hotelos.reception.service;

import com.hotelos.reception.model.*;
import com.hotelos.reception.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomAssignmentService {

    private final RoomRepository roomRepository;

    public Optional<Room> assignRoom(RoomType roomType, Integer floorPreference, Boolean nearElevator) {
        log.info("Assigning room: type={}, floor={}, nearElevator={}", roomType, floorPreference, nearElevator);

        // 1. Avval floor preference bilan qidiramiz
        if (floorPreference != null) {
            List<Room> floorRooms = roomRepository
                    .findCleanRoomsByTypeAndFloor(roomType, floorPreference);
            if (!floorRooms.isEmpty()) {
                Room room = selectByElevatorPreference(floorRooms, nearElevator);
                log.info("Room assigned on preferred floor: {}", room.getRoomNumber());
                return Optional.of(room);
            }
            log.info("No rooms on floor {}, searching other floors", floorPreference);
        }

        // 2. Istalgan qavatdan qidiramiz
        List<Room> availableRooms = roomRepository
                .findCleanRoomsByTypeOrderByLastCleaned(roomType);

        if (availableRooms.isEmpty()) {
            log.warn("No clean rooms available for type: {}", roomType);
            return Optional.empty();
        }

        Room room = selectByElevatorPreference(availableRooms, nearElevator);
        log.info("Room assigned: {}", room.getRoomNumber());
        return Optional.of(room);
    }

    private Room selectByElevatorPreference(List<Room> rooms, Boolean nearElevator) {
        if (nearElevator == null || !nearElevator) {
            return rooms.get(0);
        }
        // Lift yaqinidagi xona — toq raqamlilar lift yaqinida deb hisoblaymiz
        return rooms.stream()
                .filter(r -> r.getRoomNumber() % 2 != 0)
                .findFirst()
                .orElse(rooms.get(0));
    }
}