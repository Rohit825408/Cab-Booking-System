package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@Builder
public class RideSearchResponseDto {
    private Long rideId;
    private String source;
    private String destination;
    //private LocalTime departureTime;
    private Double price;
    private int availableSeats;
    private String driverName;
    //private double driverRating;

}
