package com.hotelos.reception.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Integer roomNumber;

    private Integer floor;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @Enumerated(EnumType.STRING)
    private RoomStatus status;

    private BigDecimal pricePerNight;

    private Integer capacity;

    private LocalDateTime lastCleanedAt;

    private Boolean hasBalcony;

    private Boolean isAccessible;
}


















// Asosiy xodim klassi
//public abstract class Xodim {
//    protected String ism;
//    protected String familya;
//    protected String lavozim;
//    protected LocalDateTime ishBoshlaganVaqt;
//
//    public abstract void vazifaBajarish(Object vazifa);
//
//    public String tolaIsm() {
//        return ism + " " + familya;
//    }
//}
//
//// Tozalovchi klassi meros oladi
//public class Tozalovchi extends Xodim {
//    private Integer hozirgiQavat;
//
//    @Override
//    public void vazifaBajarish(Object vazifa) {
//        HousekeepingTask task = (HousekeepingTask) vazifa;
//        System.out.println(tolaIsm() + " xona " +
//                task.getRoomNumber() + " ni tozalamoqda");
//    }
//}
//
//// Texnik klassi meros oladi
//public class Texnik extends Xodim {
//    private String mutaxassislik;
//
//    @Override
//    public void vazifaBajarish(Object vazifa) {
//        MaintenanceRequest request = (MaintenanceRequest) vazifa;
//        System.out.println(tolaIsm() + " xona " +
//                request.getRoomNumber() + " muammosini hal qilmoqda");
//    }
//}










