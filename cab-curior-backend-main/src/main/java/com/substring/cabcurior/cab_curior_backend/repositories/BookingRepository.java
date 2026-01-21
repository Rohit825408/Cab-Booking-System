package com.substring.cabcurior.cab_curior_backend.repositories;

import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long>{

    Optional<Booking> findByIdAndPassengerId(Long bookingId,Long passengerId);

    //    List<Booking> findByPassengerId(Long passengerId);
//
//    List<Booking> findByRideId(Long rideId);
//    List<Booking>findByRide_Driver(User driver);
}
