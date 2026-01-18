package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.VehicleDto;
import com.substring.cabcurior.cab_curior_backend.entities.Vehicle;

import java.util.List;

public interface VehicleService {
    Vehicle addVehicle(VehicleDto dto);
        List<Vehicle> getMyVehicles();

}
