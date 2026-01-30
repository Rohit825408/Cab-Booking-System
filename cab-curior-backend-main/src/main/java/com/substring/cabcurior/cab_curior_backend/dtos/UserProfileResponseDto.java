package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileResponseDto {

    private Long userId;
    private String email;
    private String name;
    private LocalDate dob;
    private String gender;
    private String phone;
    private boolean emailVerified;
    private String profileImageUrl;
    private boolean profileCompleted;
}
