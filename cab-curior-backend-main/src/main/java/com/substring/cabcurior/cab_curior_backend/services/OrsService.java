package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.OrsRouteResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class OrsService {

    @Value("${ors.api.key}")
    private String apiKey;
    @Value("${ors.base.url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public OrsRouteResponse.Summary getRoute(
            double sourceLat,
            double sourceLng,
            double destLat,
            double destLng
    ) {
        String url = "https://api.openrouteservice.org/v2/directions/driving-car";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", apiKey);

        Map<String, Object> body = Map.of(
                "coordinates", List.of(
                        List.of(sourceLng, sourceLat),
                        List.of(destLng, destLat)
                )
        );

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(body, headers);

        ResponseEntity<OrsRouteResponse> response =
                restTemplate.postForEntity(
                        url,
                        entity,
                        OrsRouteResponse.class
                );

        if (response.getBody() == null ||
                response.getBody().getRoutes().isEmpty()) {
            throw new RuntimeException("ORS route not found");
        }

        return response.getBody()
                .getRoutes()
                .get(0)
                .getSummary();
    }
}
