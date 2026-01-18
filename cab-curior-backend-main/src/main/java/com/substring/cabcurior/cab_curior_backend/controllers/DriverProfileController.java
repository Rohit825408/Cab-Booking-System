package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.DriverProfileDto;
import com.substring.cabcurior.cab_curior_backend.entities.DriverProfile;
import com.substring.cabcurior.cab_curior_backend.services.DriverProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/driver/profile")
@RequiredArgsConstructor
public class DriverProfileController {

    private final DriverProfileService service;

    @PostMapping
    public ResponseEntity<DriverProfile> createOrUpdate(
            @RequestBody DriverProfileDto dto
            ){
        return ResponseEntity.ok(service.createOrUpdateProfile(dto));
    }
    @GetMapping
    public ResponseEntity<DriverProfile> getMyProfile(){
        return ResponseEntity.ok(service.getMyProfile());
    }


}
