package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.BookingRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.BookingResponseDto;
import com.substring.cabcurior.cab_curior_backend.dtos.CancelBookingRsponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import org.apache.coyote.BadRequestException;

import java.util.List;

public interface BookingService {

    BookingResponseDto bookSeats(Long passengerId,BookingRequestDto request) throws BadRequestException;

    CancelBookingRsponseDto cancelBooking(Long bookingId,Long passengerId) throws BadRequestException;
//    Booking createBooking(BookingRequestDto dto);
//
//    Booking acceptBooking(Long BookingId);
//
//    Booking rejectBooking(Long BookingId);
//
//    Booking cancelBooking(Long bookingId);
//
//    List<Booking> myBooking();
//
//    List<Booking> driverBooking();

}
