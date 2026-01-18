package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.RideRequestDto;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.services.RideService;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v2/rides")
@AllArgsConstructor

public class RideController {
    private final RideService rideService;

    @PostMapping()
    public ResponseEntity<Ride> createRide(@RequestBody RideRequestDto ride){
        return ResponseEntity.status(HttpStatus.CREATED).body(rideService.createRides(ride));
    }

    // search rides passenger
    @GetMapping("/search")
    public ResponseEntity<List<Ride>> searchRides(
            @RequestParam String source,
            @RequestParam String destination,
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            @RequestParam String date
    ){
        List<Ride> rides = rideService.searchRides(source,destination,date);
        return ResponseEntity.ok(rides);
    }

    //get rides details
    @GetMapping("/{rideId}")
    public ResponseEntity<Ride> getRide(@PathVariable Long rideId){
        return ResponseEntity.ok(rideService.getRideById(rideId));
    }

    //cancel rides

    @PutMapping("/{rideId}")
    public ResponseEntity<Ride> cancelRide(@PathVariable Long rideId){
        return ResponseEntity.ok(rideService.cancelRide(rideId));
    }

    //complete ride

    @PutMapping("/{rideId}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable Long rideId){
        return ResponseEntity.ok(rideService.completeRide(rideId));
    }

}
