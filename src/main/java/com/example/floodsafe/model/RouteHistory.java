package com.example.floodsafe.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity

@Table(name = "route_history")

public class RouteHistory {

    @Id

    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )

    private Long id;

    private double sourceLat;

    private double sourceLon;

    private double destLat;

    private double destLon;

    private String routeType;

    private double riskScore;

    private LocalDateTime timestamp;

    public RouteHistory() {
    }

    public RouteHistory(

            double sourceLat,
            double sourceLon,

            double destLat,
            double destLon,

            String routeType,

            double riskScore,

            LocalDateTime timestamp
    ) {

        this.sourceLat = sourceLat;
        this.sourceLon = sourceLon;

        this.destLat = destLat;
        this.destLon = destLon;

        this.routeType = routeType;

        this.riskScore = riskScore;

        this.timestamp = timestamp;
    }
    public Long getId() {

    return id;
}

public double getSourceLat() {

    return sourceLat;
}

public double getSourceLon() {

    return sourceLon;
}

public double getDestLat() {

    return destLat;
}

public double getDestLon() {

    return destLon;
}

public String getRouteType() {

    return routeType;
}

public double getRiskScore() {

    return riskScore;
}

public LocalDateTime getTimestamp() {

    return timestamp;
}
}