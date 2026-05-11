package com.example.floodsafe.dto.geojson;

import java.util.List;

public class GeoJsonResponse {

    private String type;

    private List<GeoJsonFeature> features;

    public GeoJsonResponse(
            String type,
            List<GeoJsonFeature> features) {

        this.type = type;
        this.features = features;
    }

    public String getType() {
        return type;
    }

    public List<GeoJsonFeature> getFeatures() {
        return features;
    }
}