package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.BookRideRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.BookingResponseDto;

public interface BookingService {

    BookingResponseDto bookRide(BookRideRequestDto request);

    void cancelBooking(Long bookingId);
}
