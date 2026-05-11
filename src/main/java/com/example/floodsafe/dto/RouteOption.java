package com.example.floodsafe.dto;

import java.util.List;

public class RouteOption {

    private String routeType;

    private double distance;

    private double time;

    private double riskScore;

    private String safetyLevel;

    private String color;

    private List<List<Double>> coordinates;

    public RouteOption(
            String routeType,
            double distance,
            double time,
            double riskScore,
            String safetyLevel,
            String color,
            List<List<Double>> coordinates) {

        this.routeType = routeType;
        this.distance = distance;
        this.time = time;
        this.riskScore = riskScore;
        this.safetyLevel = safetyLevel;
        this.color = color;
        this.coordinates = coordinates;
    }

    public String getRouteType() {
        return routeType;
    }

    public double getDistance() {
        return distance;
    }

    public double getTime() {
        return time;
    }

    public double getRiskScore() {
        return riskScore;
    }

    public String getSafetyLevel() {
        return safetyLevel;
    }

    public String getColor() {
        return color;
    }

    public List<List<Double>> getCoordinates() {
        return coordinates;
    }
}