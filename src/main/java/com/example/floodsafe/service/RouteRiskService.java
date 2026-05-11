package com.example.floodsafe.service;

import com.example.floodsafe.model.FloodZone;

import com.graphhopper.util.PointList;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

@Service
public class RouteRiskService {

    @Autowired
    private FloodZoneService floodZoneService;

    public double calculateRisk(
            PointList points) {

        double riskScore = 0;

        for (int i = 0; i < points.size(); i++) {

            double lat = points.getLat(i);

            double lon = points.getLon(i);

            for (FloodZone zone :
                    floodZoneService.getZones()) {

                double distance =
                        calculateDistanceMeters(

                                lat,
                                lon,

                                zone.getLatitude(),
                                zone.getLongitude()
                        );

                if (distance <= zone.getRadius()) {

                    switch (
                            zone.getSeverity()) {

                        case "HIGH":
                            riskScore += 10;
                            break;

                        case "MEDIUM":
                            riskScore += 5;
                            break;

                        case "LOW":
                            riskScore += 2;
                            break;
                    }
                }
            }
        }

        return riskScore;
    }

    // HAVERSINE FORMULA

    private double calculateDistanceMeters(

            double lat1,
            double lon1,

            double lat2,
            double lon2) {

        double R = 6371000;

        double dLat =
                Math.toRadians(
                        lat2 - lat1
                );

        double dLon =
                Math.toRadians(
                        lon2 - lon1
                );

        double a =
                Math.sin(dLat / 2)
                        * Math.sin(dLat / 2)

                        +

                        Math.cos(
                                Math.toRadians(lat1)
                        )

                        *

                        Math.cos(
                                Math.toRadians(lat2)
                        )

                        *

                        Math.sin(dLon / 2)
                        * Math.sin(dLon / 2);

        double c =
                2 * Math.atan2(
                        Math.sqrt(a),
                        Math.sqrt(1 - a)
                );

        return R * c;
    }
}