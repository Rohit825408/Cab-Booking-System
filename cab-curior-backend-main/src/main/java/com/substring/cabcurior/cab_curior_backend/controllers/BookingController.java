package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.BookingRequestDto;
import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import com.substring.cabcurior.cab_curior_backend.services.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/bookings")
public class BookingController {
    private final BookingService bookingService;


    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    //passenger book ride
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequestDto dto){

       return ResponseEntity.ok(bookingService.createBooking(dto));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Booking>> myBooking(){
        return ResponseEntity.ok(bookingService.myBooking());
    }

    //Driver accept booking
    @PutMapping("/{bookingId}/accept")
    public ResponseEntity<Booking> acceptBooking(
            @PathVariable Long bookingId
    ){
        Booking booking = bookingService.acceptBooking(bookingId);
        return ResponseEntity.ok(booking);

    }

    //Driver reject booking
    @PutMapping("/{bookingId}/reject")
    public ResponseEntity<Booking> rejectBooking(
            @PathVariable Long bookingId
    ){
        Booking booking = bookingService.rejectBooking(bookingId);
        return ResponseEntity.ok(booking);

    }
    //Passenger cancel booking
    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<Booking> cancelBooking(
            @PathVariable Long bookingId
    ){
        Booking booking = bookingService.cancelBooking(bookingId);
        return ResponseEntity.ok(booking);
    }


}
