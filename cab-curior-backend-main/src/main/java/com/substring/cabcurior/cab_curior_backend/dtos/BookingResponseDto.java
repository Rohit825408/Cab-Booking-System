package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BookingResponseDto {
    private Long bookingId;
    private String message;

}
