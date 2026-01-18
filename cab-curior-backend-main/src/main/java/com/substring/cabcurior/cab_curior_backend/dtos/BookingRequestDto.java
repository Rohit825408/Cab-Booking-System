package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequestDto {
    private Long rideId;
    private int seats;

    private String source;
    private String destination;
    private String date;

}
