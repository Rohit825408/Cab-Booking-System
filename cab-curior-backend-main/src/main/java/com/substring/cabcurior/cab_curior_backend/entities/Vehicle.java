package com.substring.cabcurior.cab_curior_backend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name ="vehicles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private int vehicleNo;
    private String model;
    private String color;
    private String registrationNumber;
    private int seatCapacity;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    @JsonIgnore
    private User driver;

}
