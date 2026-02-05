package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.RideCreateDto;
import com.substring.cabcurior.cab_curior_backend.dtos.RideSearchRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.RideSearchResponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;

import java.util.List;

public interface RideService {

    List<RideSearchResponseDto> searchRides(RideSearchRequestDto request);


    Ride createRides(RideCreateDto dto);
    Ride getRideById(Long rideId);
    Ride cancelRide(Long rideId);
    Ride completeRide(Long rideId);




}

