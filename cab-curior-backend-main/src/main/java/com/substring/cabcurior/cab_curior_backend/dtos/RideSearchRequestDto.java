package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RideSearchRequestDto {

    private String source;
    private String destination;

    private Double sourceLat;
    private Double sourceLng;

    private Double destinationLat;
    private Double destinationLng;

    private String date;
    private Integer seats;

    //pagination
    private int page =0;
    private int size =10;

    //sorting
    private String sortBy = "pricePerSeat";
    private  String sortDir ="asc";



}
