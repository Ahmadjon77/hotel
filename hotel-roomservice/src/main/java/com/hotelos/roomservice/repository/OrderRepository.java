package com.hotelos.roomservice.repository;

import com.hotelos.roomservice.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByRoomNumber(Integer roomNumber);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByRoomNumberAndStatus(Integer roomNumber, OrderStatus status);
}