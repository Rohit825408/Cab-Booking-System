package com.substring.cabcurior.cab_curior_backend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.substring.cabcurior.cab_curior_backend.enums.BookingStatus;
import com.substring.cabcurior.cab_curior_backend.enums.RideStatus;
import jakarta.persistence.*;
import lombok.*;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name ="rides")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter

public class Ride {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String source;
    @Column(nullable = false)
    private Double sourceLat;
    @Column(nullable = false)
    private Double sourceLng;

    @Column(nullable = false)
    private String destination;
    @Column(nullable = false)
    private Double destinationLat;
    @Column(nullable = false)
    private Double destinationLng;

    private Double distanceKm;
    private Integer durationMin;


    @Column(nullable = false)
    private int availableSeats;

    private Double price;

    private String vehicleType;

    private boolean active =true;

    private LocalDate rideDate;

    private LocalTime rideTime;

    private Double pricePerSeat;

    @Enumerated(EnumType.STRING)
    private RideStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    @JsonIgnore
    private User driver;


}
