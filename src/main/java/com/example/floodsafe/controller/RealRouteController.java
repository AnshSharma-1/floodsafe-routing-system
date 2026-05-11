package com.example.floodsafe.controller;

import com.example.floodsafe.dto.RealRouteRequest;

import com.example.floodsafe.service.RealRouteService;
import com.example.floodsafe.service.RouteRiskService;

import com.graphhopper.ResponsePath;
import com.graphhopper.util.PointList;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController

@RequestMapping("/api/real")

@CrossOrigin("*")

public class RealRouteController {

    @Autowired
    private RealRouteService realRouteService;

    @Autowired
    private RouteRiskService routeRiskService;

    @PostMapping("/route")
    public Map<String, Object> getRoute(

            @RequestBody
            RealRouteRequest request) {

        ResponsePath path =
                realRouteService.getRoute(

                        request.getSourceLat(),
                        request.getSourceLon(),

                        request.getDestLat(),
                        request.getDestLon()
                );

        PointList points =
                path.getPoints();

        // COORDINATES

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

        // RISK SCORE

        double riskScore =
                routeRiskService.calculateRisk(
                        points
                );

        // SAFETY LEVEL

        String safetyLevel;

        if (riskScore >= 100) {

            safetyLevel = "HIGH RISK";

        } else if (riskScore >= 40) {

            safetyLevel = "MODERATE RISK";

        } else {

            safetyLevel = "SAFE";
        }

        // RESPONSE

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "distance",
                path.getDistance()
        );

        response.put(
                "time",
                path.getTime()
        );

        response.put(
                "riskScore",
                riskScore
        );

        response.put(
                "safetyLevel",
                safetyLevel
        );

        response.put(
                "coordinates",
                coordinates
        );
        boolean rerouted =
        riskScore >= 100;

        response.put(
        "rerouted",
        rerouted
        );

        return response;
    }
}