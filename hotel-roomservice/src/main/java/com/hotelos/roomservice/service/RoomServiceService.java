package com.hotelos.roomservice.service;

import com.hotelos.roomservice.config.RabbitMQConfig;
import com.hotelos.roomservice.dto.*;
import com.hotelos.roomservice.model.*;
import com.hotelos.roomservice.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceService {

    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    private final RabbitTemplate rabbitTemplate;

    @Transactional
    public Order buyurtmaYaratish(OrderRequest request) {
        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        Order order = Order.builder()
                .roomNumber(request.getRoomNumber())
                .status(OrderStatus.QABUL_QILINDI)
                .specialNotes(request.getSpecialNotes())
                .createdAt(LocalDateTime.now())
                .totalAmount(BigDecimal.ZERO)
                .build();

        Order savedOrder = orderRepository.save(order);

        for (OrderItemRequest itemReq : request.getItems()) {
            MenuItem menuItem = menuItemRepository.findById(itemReq.getMenuItemId())
                    .orElseThrow(() -> new RuntimeException("Taom topilmadi: " + itemReq.getMenuItemId()));

            BigDecimal itemTotal = menuItem.getPrice()
                    .multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            total = total.add(itemTotal);

            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .itemName(menuItem.getName())
                    .quantity(itemReq.getQuantity())
                    .price(menuItem.getPrice())
                    .category(menuItem.getCategory())
                    .build();
            items.add(orderItem);
        }

        savedOrder.setItems(items);
        savedOrder.setTotalAmount(total);
        Order finalOrder = orderRepository.save(savedOrder);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                RabbitMQConfig.ORDER_UPDATE_QUEUE,
                Map.of("orderId", finalOrder.getId(),
                        "roomNumber", finalOrder.getRoomNumber(),
                        "status", "QABUL_QILINDI",
                        "total", total.toString()));

        log.info("✅ Buyurtma yaratildi: xona {}, jami: {}", request.getRoomNumber(), total);
        return finalOrder;
    }

    @Transactional
    public Order statusOzgartirish(Long orderId, OrderStatus yangiStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Buyurtma topilmadi: " + orderId));

        order.setStatus(yangiStatus);
        if (yangiStatus == OrderStatus.YETKAZILDI) {
            order.setDeliveredAt(LocalDateTime.now());
        }

        Order saved = orderRepository.save(order);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                RabbitMQConfig.ORDER_UPDATE_QUEUE,
                Map.of("orderId", saved.getId(),
                        "roomNumber", saved.getRoomNumber(),
                        "status", yangiStatus.name()));

        log.info("Buyurtma holati yangilandi: {} → {}", orderId, yangiStatus);
        return saved;
    }

    public List<Order> barchangBuyurtmalar() {
        return orderRepository.findAll();
    }

    public List<Order> xonaBuyurtmalari(Integer roomNumber) {
        return orderRepository.findByRoomNumber(roomNumber);
    }

    public List<MenuItem> menu() {
        return menuItemRepository.findByAvailableTrue();
    }
}