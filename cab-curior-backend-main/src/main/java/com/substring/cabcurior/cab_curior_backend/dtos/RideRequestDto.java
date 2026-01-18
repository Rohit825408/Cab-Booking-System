package com.substring.cabcurior.cab_curior_backend.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RideRequestDto {
    private Long rideId;
    private String source;
    private String destination;
    private String date;
    @JsonFormat(pattern = "HH:MM")
    private String time;
    private Double pricePerSeat;
    private String status;
    private String driverName;

    private Integer availableSeats;


}
