package com.hotelos.roomservice.controller;

import com.hotelos.roomservice.dto.OrderRequest;
import com.hotelos.roomservice.model.*;
import com.hotelos.roomservice.service.RoomServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/roomservice")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RoomServiceController {

    private final RoomServiceService roomServiceService;

    @GetMapping("/menu")
    public ResponseEntity<List<MenuItem>> menu() {
        return ResponseEntity.ok(roomServiceService.menu());
    }

    @PostMapping("/buyurtma")
    public ResponseEntity<?> buyurtmaYaratish(@RequestBody OrderRequest request) {
        try {
            Order order = roomServiceService.buyurtmaYaratish(request);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/status/{orderId}")
    public ResponseEntity<?> statusOzgartirish(
            @PathVariable Long orderId,
            @RequestParam String status) {
        try {
            OrderStatus orderStatus = OrderStatus.valueOf(status);
            Order order = roomServiceService.statusOzgartirish(orderId, orderStatus);
            return ResponseEntity.ok(order);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/buyurtmalar")
    public ResponseEntity<List<Order>> barchangBuyurtmalar() {
        return ResponseEntity.ok(roomServiceService.barchangBuyurtmalar());
    }

    @GetMapping("/buyurtmalar/{roomNumber}")
    public ResponseEntity<List<Order>> xonaBuyurtmalari(@PathVariable Integer roomNumber) {
        return ResponseEntity.ok(roomServiceService.xonaBuyurtmalari(roomNumber));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Room Service ishlayapti!");
    }
}