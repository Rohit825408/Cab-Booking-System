//package com.substring.cabcurior.cab_curior_backend.services.impl;
//
//import com.substring.cabcurior.cab_curior_backend.entities.Ride;
//import com.substring.cabcurior.cab_curior_backend.entities.User;
//import com.substring.cabcurior.cab_curior_backend.repositories.RideRepository;
//import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
//import com.substring.cabcurior.cab_curior_backend.services.PassengerService;
//import com.substring.cabcurior.cab_curior_backend.services.RideService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.util.List;
//@Service
//@RequiredArgsConstructor
//public class PassengerServiceImpl implements PassengerService {
//
//    private final RideService rideService;
//
//    @Override
//    public List<Ride> searchRides(
//            String source, String destination, LocalDate date, int passengers
//    ) throws IllegalAccessException {
//
//        if(source == null || destination == null || date == null){
//            throw new IllegalAccessException("source ,destination and date are required");
//        }
//        if(passengers <= 0){
//            throw new IllegalAccessException("passenger must be at least 1");
//        }
//
//        return rideService.searchRides(
//                source.trim(),
//                destination.trim(),
//                date,
//                passengers
//
//        );
//    }
//
//    @Override
//    public void bookRide(Long rideid, int seats) throws IllegalAccessException {
//
//        if (seats <= 0){
//            throw new IllegalAccessException("seats must be atleat 1");
//        }
//
//        String passengerEmail =  SecurityContextHolder.getContext().getAuthentication()
//                .getName();
//
//        rideService.reduceSeats(rideid,seats);
//
//
//
//
//    }
//}
