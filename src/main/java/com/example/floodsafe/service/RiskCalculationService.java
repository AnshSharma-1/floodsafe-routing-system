package com.example.floodsafe.service;

import com.example.floodsafe.model.Edge;
import com.example.floodsafe.model.RouteMode;
import org.springframework.stereotype.Service;

@Service
public class RiskCalculationService {

    public double calculateWeight(Edge edge, RouteMode mode) {

        double length = edge.getLength();
        double risk = edge.getRiskScore();
        boolean blocked = edge.isBlocked();

        double scaledRisk = risk * 10;

        switch (mode) {

            case SHORTEST:
                return length;

            case SAFE:
                if (blocked) {
                    return length * 1000;
                }
                return length * (1 + scaledRisk * 20);

            case BALANCED:
                return length * (1 + scaledRisk * 5);

            case UNSAFE:
                return Math.max(length * (1 - scaledRisk * 0.9), 0.01);

            default:
                return length;
        }
    }
}