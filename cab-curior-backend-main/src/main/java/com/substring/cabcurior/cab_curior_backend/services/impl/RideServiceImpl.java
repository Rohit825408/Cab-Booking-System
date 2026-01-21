package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.RideCreateDto;
import com.substring.cabcurior.cab_curior_backend.dtos.RideSearchRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.RideSearchResponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.Ride;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.projection.SearchRideProjection;
import com.substring.cabcurior.cab_curior_backend.repositories.RideRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.RideService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RideServiceImpl implements RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    @Override
    public List<RideSearchResponseDto> searchRides(RideSearchRequestDto request) {

        Sort sort = request.getSortDir().equalsIgnoreCase("desc")
                ? Sort.by(request.getSortBy()).descending()
                : Sort.by(request.getSortBy()).ascending();

        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize(),
                sort
        );
        Page<SearchRideProjection> page = rideRepository.searchRides(
                request.getSource(),
                request.getDestination(),
                LocalDate.parse(request.getDate()),
                request.getSeats(),
                pageable
        );
        return page.getContent().stream()
                .map(r -> RideSearchResponseDto.builder()
                        .rideId(r.getId())
                        .source(r.getSource())
                        .destination(r.getDestination())
                        .price(r.getPrice())
                        .availableSeats(r.getSeat())
                        .driverName(r.getDriverName())
                        .build()
                )
                .toList();
    }


//    @Override
//    public List<RideSearchResponseDto> searchRides(RideSearchRequestDto request) {
//
//        List<SearchRideProjection> rides = rideRepository.searchRides(
//                request.getSource(),
//                request.getDestination(),
//                LocalDate.parse(request.getDate()),
//                request.getSeats()
//        );
//        List<RideSearchResponseDto> rids= rides.stream().map(r -> RideSearchResponseDto.builder()
//                .rideId(r.getId())
//                .source(r.getSource())
//                .destination(r.getDestination())
//                .price(r.getPrice())
//                .availableSeats(r.getSeat())
//                .driverName(r.getDriverName())
//                .build()
//
//        ).toList();
//        return rids;
//    }




    @Override
    public Ride createRides(RideCreateDto dto) {

        String email = SecurityUtil.getCurrentUser() != null ? SecurityUtil.getCurrentUser().getEmail() : null;
        User driver = userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));

        Ride ride = Ride.builder()
                .source(dto.getSource())
                .destination(dto.getDestination())
                .rideDate(LocalDate.parse(dto.getDate()))
                .rideTime(LocalTime.parse(dto.getTime()))
                .pricePerSeat(dto.getPricePerSeat())
                .price(dto.getPricePerSeat())
                .availableSeats(dto.getAvailableSeats())
                .status(RideStatus.OPEN)
                .driver(driver)
                .build();
        return rideRepository.save(ride);
    }

    @Override
    public Ride getRideById(Long rideId) {
        return rideRepository.findById(rideId).orElseThrow(()-> new ResourseNotFoundException("Ride not found"));
    }

    @Override
    public Ride cancelRide(Long rideId) {
        Ride ride = getRideById(rideId);
        User currentUser = SecurityUtil.getCurrentUser();

        if(!ride.getDriver().getId().equals(currentUser.getId())){
            throw new RuntimeException(("you are not allow to cancel this ride"));
        }
        ride.setStatus(RideStatus.CANCELLED);
        return rideRepository.save(ride);

    }

    @Override
    public Ride completeRide(Long rideId) {
        Ride ride = getRideById(rideId);
        User currentUser = SecurityUtil.getCurrentUser();

        if(!ride.getDriver().getId().equals(currentUser.getId())){
            throw new RuntimeException("you are not allowed to complete this ride");
        }
        ride.setStatus(RideStatus.COMPLETED);

        return rideRepository.save(ride);
    }



}


