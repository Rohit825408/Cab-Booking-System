package com.substring.cabcurior.cab_curior_backend.dtos;

import org.springframework.http.HttpStatus;

public record ErrorResponse(
        String message,
        HttpStatus status,
        int code


) {
}
