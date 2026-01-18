package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ResetPasswordRequest {
    private String otp;
    private String email;
    private String newPassword;

}
