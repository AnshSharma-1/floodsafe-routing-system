package com.example.floodsafe.model;

public class Edge {

    private long source;

    private long destination;

    private double length;

    private double riskScore;

    private boolean blocked;

    public Edge() {
    }

    public Edge(
            long source,
            long destination,
            double length,
            double riskScore,
            boolean blocked) {

        this.source = source;
        this.destination = destination;
        this.length = length;
        this.riskScore = riskScore;
        this.blocked = blocked;
    }

    public long getSource() {
        return source;
    }

    public void setSource(long source) {
        this.source = source;
    }

    public long getDestination() {
        return destination;
    }

    public void setDestination(long destination) {
        this.destination = destination;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(double riskScore) {
        this.riskScore = riskScore;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
}