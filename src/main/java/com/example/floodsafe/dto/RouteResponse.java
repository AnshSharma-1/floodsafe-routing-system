package com.example.floodsafe.dto;

import com.example.floodsafe.dto.geojson.GeoJsonResponse;

import java.util.List;

public class RouteResponse {

    private String mode;

    private String color;

    private String safetyLevel;

    private double totalCost;

    private List<Long> path;

    private GeoJsonResponse geoJson;

    public RouteResponse(
            String mode,
            String color,
            String safetyLevel,
            double totalCost,
            List<Long> path,
            GeoJsonResponse geoJson) {

        this.mode = mode;
        this.color = color;
        this.safetyLevel = safetyLevel;
        this.totalCost = totalCost;
        this.path = path;
        this.geoJson = geoJson;
    }

    public String getMode() {
        return mode;
    }

    public String getColor() {
        return color;
    }

    public String getSafetyLevel() {
        return safetyLevel;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public List<Long> getPath() {
        return path;
    }

    public GeoJsonResponse getGeoJson() {
        return geoJson;
    }
}