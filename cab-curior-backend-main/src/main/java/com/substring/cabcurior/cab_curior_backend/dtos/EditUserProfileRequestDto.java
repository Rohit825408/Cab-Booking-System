package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class EditUserProfileRequestDto {
    private String name;
    private String email;
    private LocalDate dob;
    private String gender;


}
