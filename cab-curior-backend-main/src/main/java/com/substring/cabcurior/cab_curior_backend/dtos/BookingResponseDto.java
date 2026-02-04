package com.substring.cabcurior.cab_curior_backend.dtos;

import com.substring.cabcurior.cab_curior_backend.entities.Booking;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BookingResponseDto {

    private Long bookingId;
    private Long rideId;
    private Integer seatsBooked;
    private Double totalPrice;
    private String status;

    public static BookingResponseDto from(Booking booking) {
        return BookingResponseDto.builder()
                .bookingId(booking.getId())
                .rideId(booking.getRide().getId())
                .seatsBooked(booking.getSeatsBooked())
                .totalPrice(booking.getBookingPrice())
                .status(booking.getStatus().name())
                .build();
    }
}
