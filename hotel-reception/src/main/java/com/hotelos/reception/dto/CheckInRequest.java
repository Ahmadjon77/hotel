package com.hotelos.reception.dto;

import com.hotelos.reception.model.RoomType;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckInRequest {

    @NotBlank(message = "First name required")
    private String firstName;

    @NotBlank(message = "Last name required")
    private String lastName;

    @Email(message = "Invalid email")
    private String email;

    private String phone;

    @NotBlank(message = "Passport number required")
    private String passportNumber;

    private String nationality;

    @NotNull(message = "Room type required")
    private RoomType roomType;

    private Integer floorPreference;

    private Boolean nearElevator;

    @NotNull(message = "Check-out date required")
    private String checkOutDate;
}