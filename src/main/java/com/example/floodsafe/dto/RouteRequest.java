package com.example.floodsafe.dto;

public class RouteRequest {

    private Coordinate source;
    private Coordinate destination;

    public Coordinate getSource() {
        return source;
    }

    public void setSource(Coordinate source) {
        this.source = source;
    }

    public Coordinate getDestination() {
        return destination;
    }

    public void setDestination(Coordinate destination) {
        this.destination = destination;
    }
}