package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.BookRideRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.BookingResponseDto;
import com.substring.cabcurior.cab_curior_backend.services.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v2/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    /**
     * Passenger books a ride
     */
    @PostMapping
    public ResponseEntity<BookingResponseDto> bookRide(
            @RequestBody BookRideRequestDto request) {

        BookingResponseDto response =
                bookingService.bookRide(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    /**
     * Passenger cancels booking
     */
    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<Map<String, String>> cancelBooking(
            @PathVariable Long bookingId) {

        bookingService.cancelBooking(bookingId);
        return ResponseEntity.ok(
                Map.of("message", "Booking cancelled successfully")
        );
    }
}