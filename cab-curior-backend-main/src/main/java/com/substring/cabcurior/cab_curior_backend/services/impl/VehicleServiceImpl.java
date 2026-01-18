package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.VehicleDto;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.entities.Vehicle;
import com.substring.cabcurior.cab_curior_backend.repositories.VehicleRepository;
import com.substring.cabcurior.cab_curior_backend.services.VehicleService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository repository;

    @Override
    public Vehicle addVehicle(VehicleDto dto) {
        User driver = SecurityUtil.getCurrentUser();

        Vehicle vehicle = Vehicle.builder()
                .brand(dto.getBrand())
                .vehicleNo(dto.getVehicleNo())
                .model(dto.getModel())
                .color(dto.getColor())
                .registrationNumber(dto.getRegistrationNumber())
                .seatCapacity(dto.getSeatCapacity())
                .driver(driver)
                .build();

        return repository.save(vehicle);
    }

    @Override
    public List<Vehicle> getMyVehicles() {
        return repository.findByDriver(SecurityUtil.getCurrentUser());
    }
}
