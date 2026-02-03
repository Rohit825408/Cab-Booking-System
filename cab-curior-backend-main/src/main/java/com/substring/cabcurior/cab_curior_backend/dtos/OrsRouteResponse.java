package com.substring.cabcurior.cab_curior_backend.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class OrsRouteResponse {

    private List<Route> routes;

    @Getter
    @Setter
    public static class Route {
        private Summary summary;
    }

    @Getter
    @Setter
    public static class Summary {
        private double distance; // meters
        private double duration; // seconds
    }
}
