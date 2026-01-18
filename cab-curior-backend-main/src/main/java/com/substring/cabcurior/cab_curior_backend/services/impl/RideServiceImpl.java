package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.RideRequestDto;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.RideRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.RideService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RideServiceImpl implements RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;





    @Override
    public List<Ride> searchRides(String source, String destination, String date) {
        return rideRepository.searchRides(
                source,
                destination,
                LocalDate.parse(date),
                RideStatus.OPEN
        );
    }

    @Override
    public Ride createRides(RideRequestDto rideRequestDto) {

        String email = SecurityUtil.getCurrentUser() != null ? SecurityUtil.getCurrentUser().getEmail() : null;
        User driver = userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));

        Ride ride = Ride.builder()
                .source(rideRequestDto.getSource())
                .destination(rideRequestDto.getDestination())
                .rideDate(LocalDate.parse(rideRequestDto.getDate()))
                .rideTime(LocalTime.parse(rideRequestDto.getTime()))
                .pricePerSeat(rideRequestDto.getPricePerSeat())
                .availableSeats(rideRequestDto.getAvailableSeats())
                .status(RideStatus.OPEN)
                .driver(driver)
                .build();
        return rideRepository.save(ride);
    }

    @Override
    public Ride getRideById(Long rideId) {
        return rideRepository.findById(rideId).orElseThrow(()-> new ResourseNotFoundException("Ride not found"));
    }

    @Override
    public Ride cancelRide(Long rideId) {
        Ride ride = getRideById(rideId);
        User currentUser = SecurityUtil.getCurrentUser();

        if(!ride.getDriver().getId().equals(currentUser.getId())){
            throw new RuntimeException(("you are not allow to cancel this ride"));
        }
        ride.setStatus(RideStatus.CANCELLED);
        return rideRepository.save(ride);

    }

    @Override
    public Ride completeRide(Long rideId) {
        Ride ride = getRideById(rideId);
        User currentUser = SecurityUtil.getCurrentUser();

        if(!ride.getDriver().getId().equals(currentUser.getId())){
            throw new RuntimeException("you are not allowed to complete this ride");
        }
        ride.setStatus(RideStatus.COMPLETED);

        return rideRepository.save(ride);
    }



}


