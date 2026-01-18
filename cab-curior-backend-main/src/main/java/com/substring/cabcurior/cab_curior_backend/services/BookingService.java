package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.BookingRequestDto;
import com.substring.cabcurior.cab_curior_backend.entities.Booking;

import java.util.List;

public interface BookingService {

    Booking createBooking(BookingRequestDto dto);

    Booking acceptBooking(Long BookingId);

    Booking rejectBooking(Long BookingId);

    Booking cancelBooking(Long bookingId);

    List<Booking> myBooking();

    List<Booking> driverBooking();

}
