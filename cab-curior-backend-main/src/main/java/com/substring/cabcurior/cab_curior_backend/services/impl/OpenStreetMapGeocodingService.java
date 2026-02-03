package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.GeoPointDto;
import com.substring.cabcurior.cab_curior_backend.services.GeocodingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OpenStreetMapGeocodingService implements GeocodingService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public GeoPointDto getLatLng(String city) {

        String url = "https://nominatim.openstreetmap.org/search"
                + "?q=" + city
                + "&format=json"
                + "&limit=1";

        List<Map<String, String>> response =
                restTemplate.getForObject(url, List.class);

        if (response == null || response.isEmpty()) {
            throw new RuntimeException("Location not found: " + city);
        }

        Map<String, String> data = response.get(0);

        return new GeoPointDto(
                Double.parseDouble(data.get("lat")),
                Double.parseDouble(data.get("lon"))
        );
    }
}
