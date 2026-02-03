package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.*;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.projection.SearchRideProjection;
import com.substring.cabcurior.cab_curior_backend.repositories.RideRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.GeocodingService;
import com.substring.cabcurior.cab_curior_backend.services.OrsService;
import com.substring.cabcurior.cab_curior_backend.services.RideService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RideServiceImpl implements RideService {

    @Value("${cab.price.base}")
    private double baseFare;

    @Value("${cab.price.per-km}")
    private double ratePerKm;


    private final RideRepository rideRepository;
    private final UserRepository userRepository;
    private final OrsService orsService;
    private final GeocodingService geocodingService;

    // ================= SEARCH RIDES =================
    @Override
    public List<RideSearchResponseDto> searchRides(RideSearchRequestDto request) {

        // 1️⃣ City → Lat/Lng (IMPORTANT)
        GeoPointDto source =
                geocodingService.getLatLng(request.getSource());

        GeoPointDto destination =
                geocodingService.getLatLng(request.getDestination());

        //add for live gps location

        Double sourceLat = request.getSourceLat();
        Double sourceLng = request.getSourceLng();
        Double destLat = request.getDestinationLat();
        Double destLng = request.getDestinationLng();

        // 🔁 Fallback only if GPS not sent
        if (sourceLat == null || sourceLng == null) {
            GeoPointDto src = geocodingService.getLatLng(request.getSource());
            sourceLat = src.getLat();
            sourceLng = src.getLng();
        }

        if (destLat == null || destLng == null) {
            GeoPointDto dest = geocodingService.getLatLng(request.getDestination());
            destLat = dest.getLat();
            destLng = dest.getLng();
        }


        // 2️⃣ Pagination (sorting optional)
        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize()
        );

        // 3️⃣ DB search (Haversine)
        Page<SearchRideProjection> page =
                rideRepository.searchRidesByLocation(
                        source.getLat(),
                        source.getLng(),
                        destination.getLat(),
                        destination.getLng(),
                        LocalDate.parse(request.getDate()),
                        request.getSeats() != null ? request.getSeats() : 1,
                        5.0,   // source radius (km)
                        5.0,   // destination radius (km)
                        pageable
                );

        // 4️⃣ Response mapping
        return page.getContent().stream()
                .map(r -> RideSearchResponseDto.builder()
                        .rideId(r.getRideId())
                        .source(r.getSource())
                        .destination(r.getDestination())
                        .pricePerSeat(r.getPricePerSeat())
                        .availableSeats(r.getSeat())
                        .driverName(r.getDriverName())
                        //.distanceKm(r.getTripDistance())
                        .durationMin(r.getDurationMin())
                        .distanceKm(r.getDistanceKm())

                        // nearest pickup distance
                        .pickupDistanceKm(r.getSourceDistance())
                        .dropDistanceKm(r.getDestinationDistance())
                        .build()
                )
                .toList();
    }

    // ================= CREATE RIDE =================
    @Override
    public Ride createRides(RideCreateDto dto) {

        String email = SecurityUtil.getCurrentUser().getEmail();

        User driver = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔹 Geocoding
        GeoPointDto source = geocodingService.getLatLng(dto.getSource());
        GeoPointDto destination = geocodingService.getLatLng(dto.getDestination());

        // 1️⃣ Geocoding (city → lat/lng)
        GeoPointDto sourcePoint =
                geocodingService.getLatLng(dto.getSource());

        GeoPointDto destinationPoint =
                geocodingService.getLatLng(dto.getDestination());

        // 🔹 ORS route
        OrsRouteResponse.Summary summary =
                orsService.getRoute(
                        source.getLat(),
                        source.getLng(),
                        destination.getLat(),
                        destination.getLng()
                );

        double distanceKm = summary.getDistance() / 1000.0;
        int durationMin = (int) (summary.getDuration() / 60);

        // 🔥 PRICE LOGIC (OPTION 1)
        double pricePerKm = 12.0; // configurable later
        double totalPrice = distanceKm * pricePerKm;
        double pricePerSeat = totalPrice / dto.getAvailableSeats();

        Ride ride = Ride.builder()
                .source(dto.getSource())
                .destination(dto.getDestination())
                .sourceLat(source.getLat())
                .sourceLng(source.getLng())
                .destinationLat(destination.getLat())
                .destinationLng(destination.getLng())
                .rideDate(LocalDate.parse(dto.getDate()))
                .rideTime(LocalTime.parse(dto.getTime()))
                .availableSeats(dto.getAvailableSeats())
                .distanceKm(distanceKm)
                .durationMin(durationMin)
                .price(totalPrice)          // ✅ NOT NULL
                .pricePerSeat(pricePerSeat) // ✅ NOT NULL
                .status(RideStatus.OPEN)
                .active(true)
                .driver(driver)
                .build();

        return rideRepository.save(ride);
    }


    // ================= GET RIDE =================
    @Override
    public Ride getRideById(Long rideId) {
        return rideRepository.findById(rideId)
                .orElseThrow(() -> new ResourseNotFoundException("Ride not found"));
    }

    // ================= CANCEL RIDE =================
    @Override
    public Ride cancelRide(Long rideId) {

        Ride ride = getRideById(rideId);
        User currentUser = SecurityUtil.getCurrentUser();

        if (!ride.getDriver().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You are not allowed to cancel this ride");
        }

        ride.setStatus(RideStatus.CANCELLED);
        return rideRepository.save(ride);
    }

    // ================= COMPLETE RIDE =================
    @Override
    public Ride completeRide(Long rideId) {

        Ride ride = getRideById(rideId);
        User currentUser = SecurityUtil.getCurrentUser();

        if (!ride.getDriver().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You are not allowed to complete this ride");
        }

        ride.setStatus(RideStatus.COMPLETED);
        return rideRepository.save(ride);
    }
}


