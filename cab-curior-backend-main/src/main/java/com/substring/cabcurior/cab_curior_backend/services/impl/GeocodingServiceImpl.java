package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.GeoPointDto;
import com.substring.cabcurior.cab_curior_backend.dtos.GeoCodingResponse;
import com.substring.cabcurior.cab_curior_backend.services.GeocodingService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Primary
public class GeocodingServiceImpl implements GeocodingService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public GeoPointDto getLatLng(String city) {

        String url = "https://nominatim.openstreetmap.org/search" +
                "?q=" + city +
                "&format=json&limit=1";

        GeoCodingResponse[] response =
                restTemplate.getForObject(url, GeoCodingResponse[].class);

        if (response == null || response.length == 0) {
            throw new RuntimeException("Location not found: " + city);
        }

        return new GeoPointDto(
                Double.parseDouble(response[0].getLat()),
                Double.parseDouble(response[0].getLon())
        );
    }
}
