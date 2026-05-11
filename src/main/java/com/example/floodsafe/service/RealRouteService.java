package com.example.floodsafe.service;

import com.example.floodsafe.config.GraphHopperConfig;
import com.example.floodsafe.model.FloodZone;

import com.graphhopper.GHRequest;
import com.graphhopper.GHResponse;
import com.graphhopper.GraphHopper;
import com.graphhopper.ResponsePath;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

@Service
public class RealRouteService {

    @Autowired
    private RouteRiskService routeRiskService;

    @Autowired
    private FloodZoneService floodZoneService;

    public ResponsePath getRoute(

            double sourceLat,
            double sourceLon,

            double destLat,
            double destLon) {

        GraphHopper hopper =
                GraphHopperConfig.getHopper();

        // FIRST ROUTE

        ResponsePath initialPath =
                generateRoute(

                        hopper,

                        sourceLat,
                        sourceLon,

                        destLat,
                        destLon
                );

        double initialRisk =
                routeRiskService.calculateRisk(
                        initialPath.getPoints()
                );

        // IF SAFE ENOUGH

        if (initialRisk < 100) {

            return initialPath;
        }

        System.out.println(
                "Dangerous route detected. Trying safer alternative..."
        );

        // TAKE FIRST FLOOD ZONE

        FloodZone zone =
                floodZoneService
                        .getZones()
                        .get(0);

        // CREATE DETOUR POINT

        double detourLat =
                zone.getLatitude() + 0.05;

        double detourLon =
                zone.getLongitude() + 0.05;

        // SAFE ROUTE WITH DETOUR

        GHRequest request =
                new GHRequest()

                        .addPoint(
                                new com.graphhopper.util.shapes.GHPoint(
                                        sourceLat,
                                        sourceLon
                                )
                        )

                        .addPoint(
                                new com.graphhopper.util.shapes.GHPoint(
                                        detourLat,
                                        detourLon
                                )
                        )

                        .addPoint(
                                new com.graphhopper.util.shapes.GHPoint(
                                        destLat,
                                        destLon
                                )
                        )

                        .setProfile("car");

        GHResponse response =
                hopper.route(request);

        if (response.hasErrors()) {

            throw new RuntimeException(
                    response.getErrors().toString()
            );
        }

        return response.getBest();
    }

    // NORMAL ROUTE GENERATION

    private ResponsePath generateRoute(

            GraphHopper hopper,

            double sourceLat,
            double sourceLon,

            double destLat,
            double destLon) {

        GHRequest request =
                new GHRequest(

                        sourceLat,
                        sourceLon,

                        destLat,
                        destLon
                )

                .setProfile("car");

        GHResponse response =
                hopper.route(request);

        if (response.hasErrors()) {

            throw new RuntimeException(
                    response.getErrors().toString()
            );
        }

        return response.getBest();
    }
}