package com.example.floodsafe.dto;

public class RealRouteRequest {

    private double sourceLat;
    private double sourceLon;

    private double destLat;
    private double destLon;

    public double getSourceLat() {
        return sourceLat;
    }

    public void setSourceLat(double sourceLat) {
        this.sourceLat = sourceLat;
    }

    public double getSourceLon() {
        return sourceLon;
    }

    public void setSourceLon(double sourceLon) {
        this.sourceLon = sourceLon;
    }

    public double getDestLat() {
        return destLat;
    }

    public void setDestLat(double destLat) {
        this.destLat = destLat;
    }

    public double getDestLon() {
        return destLon;
    }

    public void setDestLon(double destLon) {
        this.destLon = destLon;
    }
}