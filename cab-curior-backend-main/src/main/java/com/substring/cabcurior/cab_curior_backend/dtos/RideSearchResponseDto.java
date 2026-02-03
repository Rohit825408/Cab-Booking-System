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
    private Double pricePerSeat;
    private int availableSeats;
    private String driverName;

    private Double distanceKm;
    private Integer durationMin;

    private Double pickupDistanceKm;
    private Double dropDistanceKm;

    //private double driverRating;



}
