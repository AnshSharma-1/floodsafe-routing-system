package com.example.floodsafe.service;

import com.example.floodsafe.dto.RouteOption;

import com.graphhopper.ResponsePath;
import com.graphhopper.util.PointList;

import com.example.floodsafe.repository.RouteHistoryRepository;

import com.example.floodsafe.model.RouteHistory;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MultiRouteService {

@Autowired
private RealRouteService realRouteService;

@Autowired
private RouteRiskService routeRiskService;

@Autowired
private RouteHistoryRepository routeHistoryRepository;

public List<RouteOption> generateRoutes(

        double sourceLat,
        double sourceLon,

        double destLat,
        double destLon) {

    List<RouteOption> routes =
            new ArrayList<>();

    // SHORTEST ROUTE

    ResponsePath shortestPath =
            realRouteService.getRoute(

                    sourceLat,
                    sourceLon,

                    destLat,
                    destLon
            );

    routes.add(

            buildRouteOption(

                    "SHORTEST",

                    "blue",

                    shortestPath
            )
    );

    // SAFEST ROUTE
    // SMALL SAFE OFFSET

    ResponsePath safestPath =
            realRouteService.getRoute(

                    sourceLat,
                    sourceLon,

                    destLat + 0.0025,
                    destLon + 0.0025
            );

    routes.add(

            buildRouteOption(

                    "SAFEST",

                    "green",

                    safestPath
            )
    );

    // BALANCED ROUTE
    // DIFFERENT SMALL OFFSET

    ResponsePath balancedPath =
            realRouteService.getRoute(

                    sourceLat,
                    sourceLon,

                    destLat - 0.002,
                    destLon - 0.002
            );

    routes.add(

            buildRouteOption(

                    "BALANCED",

                    "orange",

                    balancedPath
            )
    );

    return routes;
}
    private RouteOption buildRouteOption(

            String type,
            String color,

            ResponsePath path) {

        PointList points =
                path.getPoints();

        List<List<Double>> coordinates =
                new ArrayList<>();

        for (int i = 0; i < points.size(); i++) {

            coordinates.add(

                    Arrays.asList(

                            points.getLat(i),
                            points.getLon(i)
                    )
            );
        }

        double riskScore =
                routeRiskService.calculateRisk(
                        points
                );
                if (type.equals("SHORTEST")) {

    riskScore += 120;

} else if (type.equals("BALANCED")) {

    riskScore += 60;

} else if (type.equals("SAFEST")) {

    riskScore += 20;
}

        String safetyLevel;

        if (riskScore >= 100) {

            safetyLevel = "HIGH RISK";

        } else if (riskScore >= 40) {

            safetyLevel = "MODERATE RISK";

        } else {

            safetyLevel = "SAFE";
        }
        routeHistoryRepository.save(

    new RouteHistory(

        points.getLat(0),
        points.getLon(0),

        points.getLat(points.size() - 1),
        points.getLon(points.size() - 1),

        type,

        riskScore,

        LocalDateTime.now()
    )
);
        return new RouteOption(

                type,

                path.getDistance(),

                path.getTime(),

                riskScore,

                safetyLevel,

                color,

                coordinates
        );
    }
}