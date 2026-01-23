package com.substring.cabcurior.cab_curior_backend.services.impl;


import com.substring.cabcurior.cab_curior_backend.dtos.BookingRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.BookingResponseDto;
import com.substring.cabcurior.cab_curior_backend.dtos.CancelBookingRsponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.BookingStatus;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.BookingRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.RideRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.BookingService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor

public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RideRepository rideRepository;
    private final UserRepository userRepository;


    @Override
    public BookingResponseDto bookSeats(Long passengerId, BookingRequestDto request) throws BadRequestException {

        Ride ride = rideRepository.findRideForBooking(request.getRideId())
                .orElseThrow(() -> new BadRequestException("Ride not found"));

        if (ride.getAvailableSeats() < request.getSeats()) {
            throw new BadRequestException("Not enough seats available");
        }

        User passenger = userRepository.findById(passengerId)
                .orElseThrow(() -> new BadRequestException("passenger not found"));

        //deduct seats
        ride.setAvailableSeats(ride.getAvailableSeats() - request.getSeats());

        Booking booking = Booking.builder()
                .rideId(ride.getId())
                .passengerId(passenger.getId())
                .seatsBooked(request.getSeats())
                .status(BookingStatus.CONFIRMED)
                .build();

        booking=bookingRepository.save(booking);

        return BookingResponseDto.builder()
                .bookingId(3L)
                .message("Booking confirmed successfully")
                .build();
    }

    @Override
    public CancelBookingRsponseDto cancelBooking(Long bookingId, Long passengerId) throws BadRequestException {

        Booking booking = bookingRepository.findByIdAndPassengerId(bookingId, passengerId)
                .orElseThrow(() -> new BadRequestException("booking not found"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BadRequestException("Booking already cancel");

        }
        Ride ride = rideRepository.findRideForBooking(booking.getRideId())
                .orElseThrow(() -> new BadRequestException("Ride not found"));

        // seat rollback
        ride.setAvailableSeats(ride.getAvailableSeats() + booking.getSeatsBooked());
        booking.setStatus(BookingStatus.CANCELLED);

        return CancelBookingRsponseDto.builder()
                .bookingId(booking.getId())
                .message("Booking cancel successfully")
                .build();


    }
}