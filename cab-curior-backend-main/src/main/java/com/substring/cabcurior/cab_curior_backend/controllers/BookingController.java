package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.BookingRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.BookingResponseDto;
import com.substring.cabcurior.cab_curior_backend.dtos.CancelBookingRsponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import com.substring.cabcurior.cab_curior_backend.services.BookingService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    @PostMapping("/{passengerId}")
    public BookingResponseDto bookRide(
            @PathVariable Long passengerId,
            @RequestBody BookingRequestDto request

    ) throws BadRequestException {
        return bookingService.bookSeats(passengerId,request);
    }

    @DeleteMapping("/{bookingId}")
    public CancelBookingRsponseDto cancelBooking(@PathVariable Long bookingId) throws BadRequestException {
        Long passengerId = SecurityUtil.getCurrentUser().getId();
        return bookingService.cancelBooking(bookingId,passengerId);
    }
}
