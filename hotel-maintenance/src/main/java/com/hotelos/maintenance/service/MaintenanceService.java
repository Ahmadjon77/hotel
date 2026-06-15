package com.hotelos.maintenance.service;

import com.hotelos.maintenance.config.RabbitMQConfig;
import com.hotelos.maintenance.dto.MaintenanceRequestDto;
import com.hotelos.maintenance.model.*;
import com.hotelos.maintenance.repository.MaintenanceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final RabbitTemplate rabbitTemplate;

    private static final List<String> TEXNIKLAR = List.of(
            "Sardor Umarov", "Jasur Karimov", "Bobur Rahimov", "Dilshod Yusupov"
    );

    @Transactional
    public MaintenanceRequest muammoQabulQilish(MaintenanceRequestDto dto) {
        String tayinlanganTexnik = texnikTayinlash();

        MaintenanceRequest request = MaintenanceRequest.builder()
                .roomNumber(dto.getRoomNumber())
                .floor(dto.getRoomNumber() / 100)
                .muammoTavsifi(dto.getMuammoTavsifi())
                .shoshilinchlik(dto.getShoshilinchlik())
                .status(MaintenanceStatus.KUTILMOQDA)
                .tayinlanganTexnik(tayinlanganTexnik)
                .yaratilganVaqt(LocalDateTime.now())
                .build();

        MaintenanceRequest saved = maintenanceRepository.save(request);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                RabbitMQConfig.MAINTENANCE_QUEUE,
                Map.of("id", saved.getId(),
                        "roomNumber", saved.getRoomNumber(),
                        "shoshilinchlik", saved.getShoshilinchlik().name(),
                        "texnik", tayinlanganTexnik,
                        "status", "KUTILMOQDA"));

        log.info("🔧 Muammo qabul qilindi: xona {}, shoshilinchlik: {}, texnik: {}",
                dto.getRoomNumber(), dto.getShoshilinchlik(), tayinlanganTexnik);
        return saved;
    }

    @Transactional
    public MaintenanceRequest boshlash(Long id) {
        MaintenanceRequest request = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Muammo topilmadi: " + id));

        request.setStatus(MaintenanceStatus.BAJARILMOQDA);
        request.setBoshlanganVaqt(LocalDateTime.now());
        MaintenanceRequest saved = maintenanceRepository.save(request);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                RabbitMQConfig.MAINTENANCE_QUEUE,
                Map.of("id", saved.getId(), "status", "BAJARILMOQDA",
                        "roomNumber", saved.getRoomNumber()));

        log.info("🔨 Texnik ish boshladi: xona {}", request.getRoomNumber());
        return saved;
    }

    @Transactional
    public MaintenanceRequest tugatish(Long id, String yechim) {
        MaintenanceRequest request = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Muammo topilmadi: " + id));

        request.setStatus(MaintenanceStatus.BAJARILDI);
        request.setTugallanganVaqt(LocalDateTime.now());
        request.setYechimTavsifi(yechim);
        MaintenanceRequest saved = maintenanceRepository.save(request);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.HOTEL_EXCHANGE,
                RabbitMQConfig.MAINTENANCE_QUEUE,
                Map.of("id", saved.getId(), "status", "BAJARILDI",
                        "roomNumber", saved.getRoomNumber()));

        log.info("✅ Muammo hal qilindi: xona {}", request.getRoomNumber());
        return saved;
    }

    public List<MaintenanceRequest> ustuvorlikNavbati() {
        return maintenanceRepository.findPriorityQueue();
    }

    public List<MaintenanceRequest> barchangMuammolar() {
        return maintenanceRepository.findAll();
    }

    public List<MaintenanceRequest> xonaMuammolari(Integer roomNumber) {
        return maintenanceRepository.findByRoomNumber(roomNumber);
    }

    private String texnikTayinlash() {
        long faolMuammolar = maintenanceRepository
                .findByStatus(MaintenanceStatus.BAJARILMOQDA).size();
        return TEXNIKLAR.get((int) (faolMuammolar % TEXNIKLAR.size()));
    }
}