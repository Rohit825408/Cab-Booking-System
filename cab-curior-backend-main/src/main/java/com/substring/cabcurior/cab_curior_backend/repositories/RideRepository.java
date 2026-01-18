package com.substring.cabcurior.cab_curior_backend.repositories;

import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface RideRepository extends JpaRepository<Ride,Long> {
    @Query("""
                SELECT r FROM Ride r
                WHERE LOWER(r.source) LIKE LOWER(CONCAT('%', :source, '%'))
                  AND LOWER(r.destination) LIKE LOWER(CONCAT('%', :destination, '%'))
                  AND r.rideDate = :date
                  AND r.availableSeats > 0
                  AND r.active = true
                  AND r.status = :status
            """)
    List<Ride> searchRides(
            @Param("source") String source,
            @Param("destination") String destination,
            @Param("date") LocalDate date,
            @Param("status") RideStatus status
    );


    @Query("""
                SELECT r FROM Ride r
                WHERE LOWER(r.source) LIKE LOWER(CONCAT('%', :source, '%'))
                  AND LOWER(r.destination) LIKE LOWER(CONCAT('%', :destination, '%'))
                  AND r.rideDate = :date
                  AND r.availableSeats > 0
                  AND r.active = true
            """)
    List<Ride> getRiderBySourceDesDateAndSeats(
            @Param("source") String source,
            @Param("destination") String destination,
            @Param("date") LocalDate date
    );
}