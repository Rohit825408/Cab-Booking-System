package com.substring.cabcurior.cab_curior_backend.entities;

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

    @Column(nullable = false)
    private Integer seatsBooked;


    @Enumerated(EnumType.STRING)
    private BookingStatus status;


    //passenger who booked
    @ManyToOne
    @JoinColumn(name = "passenger_id",nullable = false)
    private User passenger;


    //Ride being booked
    @ManyToOne
    @JoinColumn(name = "ride_id",nullable = false)
    private Ride ride;
}
