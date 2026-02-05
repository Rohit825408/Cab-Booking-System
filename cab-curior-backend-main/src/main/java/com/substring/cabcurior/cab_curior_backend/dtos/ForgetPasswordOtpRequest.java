package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Data
public class ForgetPasswordOtpRequest {
    private String email;
}
