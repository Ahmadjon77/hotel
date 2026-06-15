package com.hotelos.reception.config;

import com.hotelos.reception.model.*;
import com.hotelos.reception.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final RoomRepository roomRepository;

    @Override
    public void run(String... args) {
        if (roomRepository.count() > 0) {
            log.info("Xonalar allaqachon mavjud, o'tkazib yuborildi...");
            return;
        }

        List<Room> rooms = new ArrayList<>();

        // 1-qavat
        rooms.add(createRoom(101, 1, RoomType.YAKKA, new BigDecimal("80.00"), 1));
        rooms.add(createRoom(102, 1, RoomType.YAKKA, new BigDecimal("80.00"), 1));
        rooms.add(createRoom(103, 1, RoomType.JUFT, new BigDecimal("120.00"), 2));
        rooms.add(createRoom(104, 1, RoomType.JUFT, new BigDecimal("120.00"), 2));
        rooms.add(createRoom(105, 1, RoomType.NOGIRONLAR, new BigDecimal("100.00"), 2));
        rooms.add(createRoom(106, 1, RoomType.LYUKS, new BigDecimal("250.00"), 2));
        rooms.add(createRoom(107, 1, RoomType.YAKKA, new BigDecimal("80.00"), 1));
        rooms.add(createRoom(108, 1, RoomType.JUFT, new BigDecimal("120.00"), 2));
        rooms.add(createRoom(109, 1, RoomType.YAKKA, new BigDecimal("80.00"), 1));
        rooms.add(createRoom(110, 1, RoomType.JUFT, new BigDecimal("120.00"), 2));

        // 2-qavat
        rooms.add(createRoom(201, 2, RoomType.YAKKA, new BigDecimal("90.00"), 1));
        rooms.add(createRoom(202, 2, RoomType.JUFT, new BigDecimal("130.00"), 2));
        rooms.add(createRoom(203, 2, RoomType.LYUKS, new BigDecimal("260.00"), 2));
        rooms.add(createRoom(204, 2, RoomType.JUFT, new BigDecimal("130.00"), 2));
        rooms.add(createRoom(205, 2, RoomType.YAKKA, new BigDecimal("90.00"), 1));
        rooms.add(createRoom(206, 2, RoomType.NOGIRONLAR, new BigDecimal("110.00"), 2));
        rooms.add(createRoom(207, 2, RoomType.JUFT, new BigDecimal("130.00"), 2));
        rooms.add(createRoom(208, 2, RoomType.YAKKA, new BigDecimal("90.00"), 1));
        rooms.add(createRoom(209, 2, RoomType.LYUKS, new BigDecimal("260.00"), 2));
        rooms.add(createRoom(210, 2, RoomType.JUFT, new BigDecimal("130.00"), 2));

        // 3-qavat
        rooms.add(createRoom(301, 3, RoomType.JUFT, new BigDecimal("140.00"), 2));
        rooms.add(createRoom(302, 3, RoomType.YAKKA, new BigDecimal("95.00"), 1));
        rooms.add(createRoom(303, 3, RoomType.LYUKS, new BigDecimal("270.00"), 2));
        rooms.add(createRoom(304, 3, RoomType.JUFT, new BigDecimal("140.00"), 2));
        rooms.add(createRoom(305, 3, RoomType.YAKKA, new BigDecimal("95.00"), 1));
        rooms.add(createRoom(306, 3, RoomType.JUFT, new BigDecimal("140.00"), 2));
        rooms.add(createRoom(307, 3, RoomType.LYUKS, new BigDecimal("270.00"), 2));
        rooms.add(createRoom(308, 3, RoomType.YAKKA, new BigDecimal("95.00"), 1));
        rooms.add(createRoom(309, 3, RoomType.JUFT, new BigDecimal("140.00"), 2));
        rooms.add(createRoom(310, 3, RoomType.NOGIRONLAR, new BigDecimal("115.00"), 2));

        // 4-qavat
        rooms.add(createRoom(401, 4, RoomType.LYUKS, new BigDecimal("300.00"), 2));
        rooms.add(createRoom(402, 4, RoomType.JUFT, new BigDecimal("150.00"), 2));
        rooms.add(createRoom(403, 4, RoomType.YAKKA, new BigDecimal("100.00"), 1));
        rooms.add(createRoom(404, 4, RoomType.JUFT, new BigDecimal("150.00"), 2));
        rooms.add(createRoom(405, 4, RoomType.LYUKS, new BigDecimal("300.00"), 2));
        rooms.add(createRoom(406, 4, RoomType.YAKKA, new BigDecimal("100.00"), 1));
        rooms.add(createRoom(407, 4, RoomType.JUFT, new BigDecimal("150.00"), 2));
        rooms.add(createRoom(408, 4, RoomType.NOGIRONLAR, new BigDecimal("120.00"), 2));
        rooms.add(createRoom(409, 4, RoomType.LYUKS, new BigDecimal("300.00"), 2));
        rooms.add(createRoom(410, 4, RoomType.JUFT, new BigDecimal("150.00"), 2));

        // 5-qavat
        rooms.add(createRoom(501, 5, RoomType.LYUKS, new BigDecimal("350.00"), 2));
        rooms.add(createRoom(502, 5, RoomType.JUFT, new BigDecimal("160.00"), 2));
        rooms.add(createRoom(503, 5, RoomType.YAKKA, new BigDecimal("110.00"), 1));
        rooms.add(createRoom(504, 5, RoomType.LYUKS, new BigDecimal("350.00"), 2));
        rooms.add(createRoom(505, 5, RoomType.JUFT, new BigDecimal("160.00"), 2));
        rooms.add(createRoom(506, 5, RoomType.YAKKA, new BigDecimal("110.00"), 1));
        rooms.add(createRoom(507, 5, RoomType.LYUKS, new BigDecimal("350.00"), 2));
        rooms.add(createRoom(508, 5, RoomType.JUFT, new BigDecimal("160.00"), 2));
        rooms.add(createRoom(509, 5, RoomType.NOGIRONLAR, new BigDecimal("130.00"), 2));
        rooms.add(createRoom(510, 5, RoomType.JUFT, new BigDecimal("160.00"), 2));

        // 6-qavat (VIP qavat)
        rooms.add(createRoom(601, 6, RoomType.LYUKS, new BigDecimal("500.00"), 2));
        rooms.add(createRoom(602, 6, RoomType.LYUKS, new BigDecimal("500.00"), 2));
        rooms.add(createRoom(603, 6, RoomType.LYUKS, new BigDecimal("500.00"), 2));
        rooms.add(createRoom(604, 6, RoomType.JUFT, new BigDecimal("200.00"), 2));
        rooms.add(createRoom(605, 6, RoomType.LYUKS, new BigDecimal("500.00"), 2));
        rooms.add(createRoom(606, 6, RoomType.JUFT, new BigDecimal("200.00"), 2));
        rooms.add(createRoom(607, 6, RoomType.LYUKS, new BigDecimal("500.00"), 2));
        rooms.add(createRoom(608, 6, RoomType.JUFT, new BigDecimal("200.00"), 2));
        rooms.add(createRoom(609, 6, RoomType.LYUKS, new BigDecimal("500.00"), 2));
        rooms.add(createRoom(610, 6, RoomType.LYUKS, new BigDecimal("500.00"), 2));

        roomRepository.saveAll(rooms);
        log.info("✅ 60 ta xona muvaffaqiyatli yaratildi! (6 qavat, har qavatda 10 ta)");
    }

    private Room createRoom(int number, int floor, RoomType type,
                            BigDecimal price, int capacity) {
        return Room.builder()
                .roomNumber(number)
                .floor(floor)
                .roomType(type)
                .status(RoomStatus.CLEAN)
                .pricePerNight(price)
                .capacity(capacity)
                .lastCleanedAt(LocalDateTime.now())
                .hasBalcony(number % 2 == 0)
                .isAccessible(type == RoomType.NOGIRONLAR)
                .build();
    }
}