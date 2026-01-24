package com.substring.cabcurior.cab_curior_backend.dtos;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UserProfileRequestDto {

    private String name;
    private LocalDate dob;

    private String phone;
    private String gender;

}
