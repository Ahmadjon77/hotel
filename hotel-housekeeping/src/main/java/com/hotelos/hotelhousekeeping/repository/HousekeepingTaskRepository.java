package com.hotelos.hotelhousekeeping.repository;

import com.hotelos.hotelhousekeeping.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface HousekeepingTaskRepository extends JpaRepository<HousekeepingTask, Long> {

    List<HousekeepingTask> findByStatus(TaskStatus status);

    List<HousekeepingTask> findByStatusOrderByCreatedAtAsc(TaskStatus status);

    Optional<HousekeepingTask> findByRoomNumberAndStatus(Integer roomNumber, TaskStatus status);

    List<HousekeepingTask> findByAssignedTo(String assignedTo);
}