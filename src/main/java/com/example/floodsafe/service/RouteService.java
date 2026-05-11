package com.example.floodsafe.service;

import com.example.floodsafe.dto.RouteResponse;
import com.example.floodsafe.model.Edge;
import com.example.floodsafe.model.RouteMode;
import com.example.floodsafe.exception.RouteNotFoundException;
import com.example.floodsafe.dto.geojson.GeoJsonResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RouteService {

    @Autowired
    private GraphService graphService;

    @Autowired
    private RiskCalculationService riskService;

    @Autowired
private GeoJsonService geoJsonService;

    // MAIN ROUTE FINDING METHOD

    public List<Long> findRoute(long source,
                                long destination,
                                RouteMode mode) {

        Map<Long, Double> distance = new HashMap<>();
        Map<Long, Long> previous = new HashMap<>();

        PriorityQueue<NodeDistance> pq =
                new PriorityQueue<>(
                        Comparator.comparingDouble(
                                NodeDistance::getDistance
                        )
                );

        // Initialize distances
        for (Long node : graphService.getNodes()) {
        distance.put(node, Double.MAX_VALUE);
        }

        distance.put(source, 0.0);

        pq.add(new NodeDistance(source, 0.0));

        while (!pq.isEmpty()) {

        NodeDistance currentNode = pq.poll();

        long current = currentNode.getNodeId();

            // Destination reached
        if (current == destination) {
                break;
        }

            // Explore neighbors
        for (Edge edge :
                graphService.getNeighbors(current)) {

                long neighbor =
                        edge.getDestination();

                double weight =
                        riskService.calculateWeight(
                                edge,
                                mode
                        );

                double newDistance =
                        distance.get(current) + weight;

                // Relaxation step
                if (newDistance <
                        distance.getOrDefault(
                                neighbor,
                                Double.MAX_VALUE
                        )) {

                distance.put(
                        neighbor,
                        newDistance
                );

                previous.put(
                        neighbor,
                        current
                );

                pq.add(
                        new NodeDistance(
                                neighbor,
                                newDistance
                        )
                );
                }
        }
        }

        return buildPath(
                previous,
                source,
                destination
        );
}

    // BUILD FINAL PATH

private List<Long> buildPath(
        Map<Long, Long> previous,
        long source,
        long destination) {

        List<Long> path =
                new ArrayList<>();

        Long current = destination;

        while (current != null) {

        path.add(current);

        current = previous.get(current);
        }

        Collections.reverse(path);

        // No valid path
        if (path.isEmpty()
                || path.get(0) != source) {

        return new ArrayList<>();
        }

        return path;
}

    // CALCULATE TOTAL ROUTE COST

    public double calculateTotalCost(
        List<Long> path,
        RouteMode mode) {

        double total = 0;

        for (int i = 0;
        i < path.size() - 1;
        i++) {

        long current = path.get(i);
        long next = path.get(i + 1);

        for (Edge edge :
                graphService.getNeighbors(current)) {

                if (edge.getDestination() == next) {

                total +=
                        riskService.calculateWeight(
                                edge,
                                mode
                        );
                }
        }
        }

        return total;
}
public RouteResponse generateRoute(
        long source,
        long destination,
        RouteMode mode) {

    List<Long> path =
            findRoute(
                    source,
                    destination,
                    mode
            );

    if (path.isEmpty()) {

        throw new RouteNotFoundException(
                "No route found between "
                        + source
                        + " and "
                        + destination
        );
    }

    double totalCost =
            calculateTotalCost(
                    path,
                    mode
            );

    GeoJsonResponse geoJson =
            geoJsonService.generateRouteGeoJson(
                    path
            );

    String color;
    String safetyLevel;

    switch (mode) {

        case SAFE:
            color = "green";
            safetyLevel = "Highly Safe";
            break;

        case SHORTEST:
            color = "blue";
            safetyLevel = "Fastest";
            break;

        case BALANCED:
            color = "orange";
            safetyLevel = "Moderate";
            break;

        case UNSAFE:
            color = "red";
            safetyLevel = "High Risk";
            break;

        default:
            color = "black";
            safetyLevel = "Unknown";
    }

    return new RouteResponse(
            mode.name(),
            color,
            safetyLevel,
            totalCost,
            path,
            geoJson
    );
}
    // INNER CLASS FOR PRIORITY QUEUE

private static class NodeDistance {

        private final long nodeId;
        private final double distance;

        public NodeDistance(long nodeId,
                        double distance) {

        this.nodeId = nodeId;
        this.distance = distance;
        }

        public long getNodeId() {
        return nodeId;
        }

        public double getDistance() {
        return distance;
        }
}
}