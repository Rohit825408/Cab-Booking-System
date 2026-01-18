//package com.substring.cabcurior.cab_curior_backend.controllers;
//
//import com.substring.cabcurior.cab_curior_backend.entities.Ride;
//import com.substring.cabcurior.cab_curior_backend.services.PassengerService;
//import com.substring.cabcurior.cab_curior_backend.services.RideService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.format.annotation.DateTimeFormat;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/v2/passenger")
//@RequiredArgsConstructor
//public class PassengerController {
//    private final PassengerService passengerService;
//    private final RideService rideService;
//
//    @GetMapping("/search")
//    public ResponseEntity<List<Ride>> searchRides(
//            @RequestParam String source,
//            @RequestParam String destination,
//
//            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
//            @RequestParam LocalDate date,
//            @RequestParam int passengers
//    ) throws IllegalAccessException {
//        return ResponseEntity.ok(
//                rideService.searchRides(source, destination, date, passengers));
//    }
//
//    @PostMapping("/book")
//    public ResponseEntity<String> bookRide(
//            @RequestParam Long rideId,
//            @RequestParam int seats
//    ) throws IllegalAccessException {
//        passengerService.bookRide(rideId,seats);
//        return ResponseEntity.ok("Ride booked successfuly");
//    }
//
//}
