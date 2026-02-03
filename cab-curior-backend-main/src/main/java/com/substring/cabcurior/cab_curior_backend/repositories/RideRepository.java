package com.substring.cabcurior.cab_curior_backend.repositories;

import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.projection.SearchRideProjection;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface RideRepository extends JpaRepository<Ride,Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM Ride r WHERE r.id = :rideId")
    Optional<Ride> findRideForBooking(@Param("rideId") Long rideId);


//    @Query(value = """
//                SELECT r.id,
//                r.price_per_seat as price ,
//                 r.source ,
//                  r.destination,
//                  r.ride_date ,
//                  r.available_seats as seat ,
//                   u.user_name as driverName
//                FROM rides r
//                inner join users u on u.user_id=r.driver_id
//                WHERE LOWER(r.source) LIKE LOWER(CONCAT('%', :source, '%'))
//                  AND LOWER(r.destination) LIKE LOWER(CONCAT('%', :destination, '%'))
//                  AND r.ride_date = :date
//                  AND r.available_seats > 0
//                  AND r.active = true
//
//            """,
//            countQuery = """
//                        SELECT COUNT(*)
//                        FROM rides r
//                        WHERE LOWER(r.source) LIKE LOWER(CONCAT('%', :source, '%'))
//                          AND LOWER(r.destination) LIKE LOWER(CONCAT('%', :destination, '%'))
//                          AND r.ride_date = :date
//                          AND r.available_seats >= :seats
//                          AND r.active = true
//                    """,
//            nativeQuery = true
//    )
//    Page<SearchRideProjection> searchRides(
//            @Param("source") String source,
//            @Param("destination") String destination,
//            @Param("date") LocalDate date,
//            @Param("seats") int seats,
//            Pageable pageable
//
//
//    );

    @Query(value = """
SELECT 
    r.id AS rideId,
    r.source AS source,
    r.destination AS destination,
    r.price_per_seat AS pricePerSeat,
    r.available_seats AS seat,
    u.user_name AS driverName,

    r.distance_km AS distanceKm,
    r.duration_min AS durationMin,

    (6371 * acos(
        cos(radians(:sourceLat)) 
        * cos(radians(r.source_lat)) 
        * cos(radians(r.source_lng) - radians(:sourceLng)) 
        + sin(radians(:sourceLat)) 
        * sin(radians(r.source_lat))
    )) AS sourceDistance,

    (6371 * acos(
        cos(radians(:destinationLat)) 
        * cos(radians(r.destination_lat)) 
        * cos(radians(r.destination_lng) - radians(:destinationLng)) 
        + sin(radians(:destinationLat)) 
        * sin(radians(r.destination_lat))
    )) AS destinationDistance

FROM rides r
JOIN users u ON u.user_id = r.driver_id

WHERE r.ride_date = :date
  AND r.available_seats >= :seats
  AND r.active = true

HAVING sourceDistance <= :sourceRadius
   AND destinationDistance <= :destinationRadius

ORDER BY sourceDistance ASC, price ASC
""",
            countQuery = """
SELECT COUNT(*)
FROM rides r
WHERE r.ride_date = :date
  AND r.available_seats >= :seats
  AND r.active = true
""",
            nativeQuery = true)
    Page<SearchRideProjection> searchRidesByLocation(
            @Param("sourceLat") Double sourceLat,
            @Param("sourceLng") Double sourceLng,
            @Param("destinationLat") Double destinationLat,
            @Param("destinationLng") Double destinationLng,
            @Param("date") LocalDate date,
            @Param("seats") int seats,
            @Param("sourceRadius") Double sourceRadius,
            @Param("destinationRadius") Double destinationRadius,
            Pageable pageable
    );




}