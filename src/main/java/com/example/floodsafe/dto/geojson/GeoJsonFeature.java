package com.example.floodsafe.dto.geojson;

import java.util.Map;

public class GeoJsonFeature {

    private String type;

    private GeoJsonGeometry geometry;

    private Map<String, Object> properties;

    public GeoJsonFeature(
            String type,
            GeoJsonGeometry geometry,
            Map<String, Object> properties) {

        this.type = type;
        this.geometry = geometry;
        this.properties = properties;
    }

    public String getType() {
        return type;
    }

    public GeoJsonGeometry getGeometry() {
        return geometry;
    }

    public Map<String, Object> getProperties() {
        return properties;
    }
}