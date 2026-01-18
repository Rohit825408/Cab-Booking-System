package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VehicleDto {
    private String brand;
    private int vehicleNo;
    private String model;
    private String color;
    private String registrationNumber;
    private int seatCapacity;

}
