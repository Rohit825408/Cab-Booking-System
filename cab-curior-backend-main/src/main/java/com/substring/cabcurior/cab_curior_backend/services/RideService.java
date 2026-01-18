package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.RideRequestDto;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;

import java.time.LocalDate;
import java.util.List;

public interface RideService {

    List<Ride> searchRides(
            String source,
            String destination,
            String date

    );


    Ride createRides(RideRequestDto rideRequestDto);
    Ride getRideById(Long rideId);
    Ride cancelRide(Long rideId);
    Ride completeRide(Long rideId);




}

