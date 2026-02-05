package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class CancelBookingRsponseDto {
    private Long bookingId;
    private String message;

}
