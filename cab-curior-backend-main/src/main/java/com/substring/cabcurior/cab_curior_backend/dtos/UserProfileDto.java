package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileDto {
    private String name;
    private String phone;
    private String emailVerified;
    private String profileImageUrl;

}
