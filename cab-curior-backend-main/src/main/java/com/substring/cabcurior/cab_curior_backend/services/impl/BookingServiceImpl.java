package com.substring.cabcurior.cab_curior_backend.services.impl;


import com.substring.cabcurior.cab_curior_backend.dtos.BookingRequestDto;
import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.BookingStatus;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.BookingRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.RideRepository;
import com.substring.cabcurior.cab_curior_backend.services.BookingService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RideRepository rideRepository;

    public BookingServiceImpl(BookingRepository bookingRepository, RideRepository rideRepository) {
        this.bookingRepository = bookingRepository;
        this.rideRepository = rideRepository;
    }

    //passenger books ride
    @Override
    public Booking createBooking(BookingRequestDto dto){

        User currentUser= SecurityUtil.getCurrentUser();
        Ride ride = rideRepository.getRiderBySourceDesDateAndSeats(dto.getSource() , dto.getDestination() , LocalDate.parse(dto.getDate())).get(0);

        //Driver can't book own ride
        if(ride.getDriver().getId().equals(currentUser.getId())){
            throw new RuntimeException("Driver cannot book own ride");

        }
        //Ride must be open
        if(ride.getStatus()!= RideStatus.OPEN){
            throw new RuntimeException("Ride is not open for booking");

        }

        //Seat validation
        if(ride.getAvailableSeats()< dto.getSeats()){
            throw new RuntimeException("Not enough seats available");

        }

        Booking booking =Booking.builder()
                .ride(ride)
                .passenger(currentUser)
                .seatsBooked(dto.getSeats())
                .status(BookingStatus.CONFIRMED)
                .build();
        return bookingRepository.save(booking);


    }



    @Override
    public Booking acceptBooking(Long bookingId) {

        User currentUser = SecurityUtil.getCurrentUser();
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()-> new RuntimeException("Booking not found"));

        Ride ride =booking.getRide();

        //only driver can accept
        if(!ride.getDriver().getId().equals(currentUser.getId())){
            throw  new RuntimeException("Only driver can accept booking");

        }
        booking.setStatus(BookingStatus.CONFIRMED);

        //Reduce seats
        ride.setAvailableSeats(ride.getAvailableSeats()- booking.getSeatsBooked());

        if (ride.getAvailableSeats()==0){
            ride.setStatus(RideStatus.FULL);
        }
        return booking;
    }

    //Driver reject booking
    @Override
    public Booking rejectBooking(Long bookingId) {

        User currentUser = SecurityUtil.getCurrentUser();
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()-> new RuntimeException("Booking not found"));

        if(!booking.getRide().getDriver().getId().equals(currentUser.getId())){
            throw new RuntimeException("Only Driver can reject booking");

        }
        booking.setStatus(BookingStatus.REJECTED);
        return booking;
    }

    //passenger cancel booking
    @Override
    public Booking cancelBooking(Long bookingId) {

        User currentUser = SecurityUtil.getCurrentUser();
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()-> new ResourseNotFoundException("Booking not found"));

        if (!booking.getPassenger().getId().equals(currentUser.getId())){
            throw new RuntimeException("Only passenger can cancel booking");

        }
        //Restore seat if already confirmed
        if(booking.getStatus() == BookingStatus.CONFIRMED){
            Ride ride = booking.getRide();
            ride.setAvailableSeats(ride.getAvailableSeats()+ booking.getSeatsBooked());
            ride.setStatus(RideStatus.OPEN);
        }
        booking.setStatus(BookingStatus.CANCELLED);
        return booking;
    }

    @Override
    public List<Booking> myBooking() {
        return bookingRepository.findByRide_Driver(SecurityUtil.getCurrentUser());


    }

    @Override
    public List<Booking> driverBooking() {

        return bookingRepository.findByRide_Driver(SecurityUtil.getCurrentUser());
    }
}
