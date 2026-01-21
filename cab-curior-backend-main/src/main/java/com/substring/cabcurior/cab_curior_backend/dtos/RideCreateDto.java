package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RideCreateDto{


    private String source;

    private String destination;

    // Format: yyyy-MM-dd
    private String date;

    // Format: HH:mm
    private String time;

    private Double pricePerSeat;

    private Integer availableSeats;
}
