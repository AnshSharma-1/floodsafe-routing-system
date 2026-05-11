package com.example.floodsafe.model;

import jakarta.persistence.*;

@Entity

@Table(name = "flood_zones")

public class FloodZone {

    @Id

    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )

    private Long id;

    private double latitude;

    private double longitude;

    private double radius;

    private String severity;

    // EMPTY CONSTRUCTOR (REQUIRED BY JPA)

    public FloodZone() {
    }

    // PARAMETERIZED CONSTRUCTOR

    public FloodZone(

            double latitude,
            double longitude,

            double radius,

            String severity
    ) {

        this.latitude = latitude;

        this.longitude = longitude;

        this.radius = radius;

        this.severity = severity;
    }

    // GETTERS

    public Long getId() {

        return id;
    }

    public double getLatitude() {

        return latitude;
    }

    public double getLongitude() {

        return longitude;
    }

    public double getRadius() {

        return radius;
    }

    public String getSeverity() {

        return severity;
    }

    // SETTERS

    public void setRadius(double radius) {

        this.radius = radius;
    }

    public void setSeverity(String severity) {

        this.severity = severity;
    }
}