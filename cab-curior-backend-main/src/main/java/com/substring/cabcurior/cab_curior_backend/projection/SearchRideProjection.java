package com.substring.cabcurior.cab_curior_backend.projection;

public interface SearchRideProjection {


    Long getRideId();
    String getSource();
    String getDestination();
    //Double getPrice();
    Double getPricePerSeat();
    Integer getSeat();
    String getDriverName();

    Double getDistanceKm();
    Integer getDurationMin();

    Double getSourceDistance();
    Double getDestinationDistance();
}
