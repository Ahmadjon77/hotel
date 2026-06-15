package com.hotelos.maintenance.controller;

import com.hotelos.maintenance.dto.MaintenanceRequestDto;
import com.hotelos.maintenance.model.MaintenanceRequest;
import com.hotelos.maintenance.service.MaintenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/maintenance")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    @PostMapping("/muammo")
    public ResponseEntity<?> muammoQabulQilish(@RequestBody MaintenanceRequestDto dto) {
        try {
            MaintenanceRequest request = maintenanceService.muammoQabulQilish(dto);
            return ResponseEntity.ok(request);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/boshlash/{id}")
    public ResponseEntity<?> boshlash(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(maintenanceService.boshlash(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/tugatish/{id}")
    public ResponseEntity<?> tugatish(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        try {
            return ResponseEntity.ok(maintenanceService.tugatish(id, body.get("yechim")));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/navbat")
    public ResponseEntity<List<MaintenanceRequest>> ustuvorlikNavbati() {
        return ResponseEntity.ok(maintenanceService.ustuvorlikNavbati());
    }

    @GetMapping("/hammasi")
    public ResponseEntity<List<MaintenanceRequest>> barchangMuammolar() {
        return ResponseEntity.ok(maintenanceService.barchangMuammolar());
    }

    @GetMapping("/xona/{roomNumber}")
    public ResponseEntity<List<MaintenanceRequest>> xonaMuammolari(
            @PathVariable Integer roomNumber) {
        return ResponseEntity.ok(maintenanceService.xonaMuammolari(roomNumber));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Maintenance Service ishlayapti!");
    }
}