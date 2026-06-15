package com.hotelos.hotelhousekeeping.service;

import com.hotelos.hotelhousekeeping.config.RabbitMQConfig;
import com.hotelos.hotelhousekeeping.dto.RoomReleasedEvent;
import com.hotelos.hotelhousekeeping.model.*;
import com.hotelos.hotelhousekeeping.repository.HousekeepingTaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class HousekeepingService {

    private final HousekeepingTaskRepository taskRepository;
    private final RabbitTemplate rabbitTemplate;
    private final org.springframework.web.client.RestTemplate restTemplate;

    @RabbitListener(queues = RabbitMQConfig.ROOM_RELEASED_QUEUE)
    @Transactional
    public void onRoomReleased(RoomReleasedEvent event) {
        log.info("Xona bo'shatildi hodisasi qabul qilindi: {}", event.getRoomNumber());

        HousekeepingTask task = HousekeepingTask.builder()
                .roomNumber(event.getRoomNumber())
                .floor(event.getRoomNumber() / 100)
                .status(TaskStatus.KUTILMOQDA)
                .priority(TaskPriority.YUQORI)
                .createdAt(LocalDateTime.now())
                .notes(event.getGuestName() + " mehmon chiqib ketdi")
                .build();

        taskRepository.save(task);
        log.info("Tozalash vazifasi yaratildi: xona {}", event.getRoomNumber());
    }

    @Transactional
    public HousekeepingTask boshlaish(Long taskId, String xodimIsmi) {
        HousekeepingTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Vazifa topilmadi: " + taskId));

        task.setStatus(TaskStatus.BAJARILMOQDA);
        task.setAssignedTo(xodimIsmi);
        task.setStartedAt(LocalDateTime.now());

        HousekeepingTask saved = taskRepository.save(task);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                "housekeeping.started",
                Map.of("roomNumber", task.getRoomNumber(), "status", "BAJARILMOQDA"));

        log.info("Tozalash boshlandi: xona {}, xodim: {}", task.getRoomNumber(), xodimIsmi);
        return saved;
    }

    @Transactional
    public HousekeepingTask tugatish(Long taskId) {
        HousekeepingTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Vazifa topilmadi: " + taskId));

        task.setStatus(TaskStatus.BAJARILDI);
        task.setCompletedAt(LocalDateTime.now());

        HousekeepingTask saved = taskRepository.save(task);

        Map<String, Object> event = Map.of(
                "roomNumber", task.getRoomNumber(),
                "status", "TOZA",
                "timestamp", LocalDateTime.now().toString());

        try {
            restTemplate.put(
                    "http://localhost:8081/api/reception/rooms/" + task.getRoomNumber() + "/status?status=CLEAN",
                    null
            );
            log.info("Xona {} CLEAN ga o'zgartirildi", task.getRoomNumber());
        } catch (Exception e) {
            log.warn("Xona statusini yangilashda xatolik: {}", e.getMessage());
        }

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                RabbitMQConfig.ROOM_CLEANED_QUEUE,
                event);

        log.info("✅ Xona tozalandi: {}", task.getRoomNumber());
        return saved;
    }

    public List<HousekeepingTask> barchangVazifalar() {
        return taskRepository.findAll();
    }

    public List<HousekeepingTask> kutilayotganVazifalar() {
        return taskRepository.findByStatusOrderByCreatedAtAsc(TaskStatus.KUTILMOQDA);
    }

    public List<HousekeepingTask> bajarilayotganVazifalar() {
        return taskRepository.findByStatus(TaskStatus.BAJARILMOQDA);
    }
}