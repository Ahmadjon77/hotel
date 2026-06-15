package com.hotelos.hotelhousekeeping.controller;

import com.hotelos.hotelhousekeeping.dto.TaskUpdateRequest;
import com.hotelos.hotelhousekeeping.model.HousekeepingTask;
import com.hotelos.hotelhousekeeping.service.HousekeepingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/housekeeping")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class HousekeepingController {

    private final HousekeepingService housekeepingService;

    @GetMapping("/vazifalar")
    public ResponseEntity<List<HousekeepingTask>> barchangVazifalar() {
        return ResponseEntity.ok(housekeepingService.barchangVazifalar());
    }

    @GetMapping("/kutilmoqda")
    public ResponseEntity<List<HousekeepingTask>> kutilayotganlar() {
        return ResponseEntity.ok(housekeepingService.kutilayotganVazifalar());
    }

    @GetMapping("/bajarilmoqda")
    public ResponseEntity<List<HousekeepingTask>> bajarilayotganlar() {
        return ResponseEntity.ok(housekeepingService.bajarilayotganVazifalar());
    }

    @PostMapping("/boshlash/{taskId}")
    public ResponseEntity<?> boshlash(
            @PathVariable Long taskId,
            @RequestBody TaskUpdateRequest request) {
        try {
            HousekeepingTask task = housekeepingService.boshlaish(taskId, request.getAssignedTo());
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/tugatish/{taskId}")
    public ResponseEntity<?> tugatish(@PathVariable Long taskId) {
        try {
            HousekeepingTask task = housekeepingService.tugatish(taskId);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Housekeeping Service ishlayapti!");
    }
}