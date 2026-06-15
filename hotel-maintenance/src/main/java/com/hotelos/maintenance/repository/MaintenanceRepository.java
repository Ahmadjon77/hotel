package com.hotelos.maintenance.repository;

import com.hotelos.maintenance.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<MaintenanceRequest, Long> {

    List<MaintenanceRequest> findByStatus(MaintenanceStatus status);

    List<MaintenanceRequest> findByRoomNumber(Integer roomNumber);

    @Query("SELECT m FROM MaintenanceRequest m WHERE m.status = 'KUTILMOQDA' ORDER BY " +
            "CASE m.shoshilinchlik WHEN 'KRITIK' THEN 1 WHEN 'YUQORI' THEN 2 WHEN 'ODDIY' THEN 3 WHEN 'PAST' THEN 4 END, " +
            "m.yaratilganVaqt ASC")
    List<MaintenanceRequest> findPriorityQueue();

    List<MaintenanceRequest> findByTayinlanganTexnik(String texnik);
}