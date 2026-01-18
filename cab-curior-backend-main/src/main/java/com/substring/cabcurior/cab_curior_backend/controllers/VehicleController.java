package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.VehicleDto;
import com.substring.cabcurior.cab_curior_backend.entities.Vehicle;
import com.substring.cabcurior.cab_curior_backend.services.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v2/driver/vehicles")
public class VehicleController {
    private final VehicleService service;

    @PostMapping
    public ResponseEntity<Vehicle> addVehicle(@RequestBody VehicleDto dto){
        return ResponseEntity.ok(service.addVehicle(dto));
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getMyVehicles(){
        return ResponseEntity.ok(service.getMyVehicles());

    }
}
