package com.substring.cabcurior.cab_curior_backend.projection;

import java.awt.print.Pageable;

public interface SearchRideProjection {

    String getDriverName();

    String getSource();

    String getDestination();

    String getDate();

    int getSeat();

    Long getId();

    Double getPrice();


}
