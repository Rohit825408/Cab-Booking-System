package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.BookRideRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.BookingResponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.BookingStatus;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import com.substring.cabcurior.cab_curior_backend.repositories.BookingRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.RideRepository;
import com.substring.cabcurior.cab_curior_backend.services.BookingService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final RideRepository rideRepository;
    private final BookingRepository bookingRepository;

    @Transactional
    @Override
    public BookingResponseDto bookRide(BookRideRequestDto request) {

        User passenger = SecurityUtil.getCurrentUser();

        Ride ride = rideRepository.findRideForBooking(request.getRideId())
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        if (!ride.isActive() || ride.getStatus() != RideStatus.OPEN) {
            throw new RuntimeException("Ride not available");
        }

        if (request.getSeats() <= 0) {
            throw new RuntimeException("Invalid seat count");
        }

        if (ride.getAvailableSeats() < request.getSeats()) {
            throw new RuntimeException("Not enough seats");
        }

        // 1️⃣ Seat deduction
        ride.setAvailableSeats(
                ride.getAvailableSeats() - request.getSeats()
        );

        if (ride.getAvailableSeats() == 0) {
            ride.setStatus(RideStatus.FULL);
        }

        // 2️⃣ Price calculation
        double totalPrice =
                ride.getPricePerSeat() * request.getSeats();

        // 3️⃣ Create booking
        Booking booking = Booking.builder()
                .ride(ride)
                .passenger(passenger)
                .seatsBooked(request.getSeats())
                .bookingPrice(totalPrice)
                .status(BookingStatus.CONFIRMED)
                .createdAt(LocalDateTime.now())
                .build();

        bookingRepository.save(booking);
        rideRepository.save(ride);

        return BookingResponseDto.from(booking);
    }

    @Transactional
    @Override
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking already cancelled");
        }

        Ride ride = booking.getRide();

        // seat restore
        ride.setAvailableSeats(
                ride.getAvailableSeats() + booking.getSeatsBooked()
        );

        ride.setStatus(RideStatus.OPEN);
        booking.setStatus(BookingStatus.CANCELLED);

        bookingRepository.save(booking);
        rideRepository.save(ride);
    }
}
