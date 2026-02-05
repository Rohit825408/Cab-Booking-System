package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.GeoPointDto;

public interface GeocodingService {
    GeoPointDto getLatLng(String city);
}
