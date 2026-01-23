package com.substring.cabcurior.cab_curior_backend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.substring.cabcurior.cab_curior_backend.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name ="bookings")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder

public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer seatsBooked;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "passenger_id", nullable = false)
////    @JsonIgnore
//    private User passenger;

    @Column(name = "passenger_id")
    private Long passengerId;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "ride_id", nullable = false)
////    @JsonIgnore
//    private Ride ride;

    @Column(name = "ride_id")
    private Long rideId;
}
