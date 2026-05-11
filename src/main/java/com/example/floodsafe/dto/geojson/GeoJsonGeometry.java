package com.example.floodsafe.dto.geojson;

import java.util.List;

public class GeoJsonGeometry {

    private String type;

    private List<List<Double>> coordinates;

    public GeoJsonGeometry(
            String type,
            List<List<Double>> coordinates) {

        this.type = type;
        this.coordinates = coordinates;
    }

    public String getType() {
        return type;
    }

    public List<List<Double>> getCoordinates() {
        return coordinates;
    }
}