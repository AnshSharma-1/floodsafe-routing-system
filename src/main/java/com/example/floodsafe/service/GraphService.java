package com.example.floodsafe.service;

import com.example.floodsafe.model.Edge;
import com.example.floodsafe.model.Node;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GraphService {

    private final Map<Long, List<Edge>> graph =
            new HashMap<>();

    private final Map<Long, Node> nodes =
            new HashMap<>();

    public void addNode(Node node) {

        nodes.put(
                node.getId(),
                node
        );
    }

    public void addEdge(Edge edge) {

        graph.putIfAbsent(
                edge.getSource(),
                new ArrayList<>()
        );

        graph.get(edge.getSource())
                .add(edge);
    }

    public List<Edge> getNeighbors(
            long nodeId) {

        return graph.getOrDefault(
                nodeId,
                new ArrayList<>()
        );
    }

    public Set<Long> getNodes() {
        return graph.keySet();
    }

    public Node getNode(long nodeId) {
        return nodes.get(nodeId);
    }

    // NEAREST NODE SEARCH

    public long findNearestNode(
            double latitude,
            double longitude) {

        double minDistance =
                Double.MAX_VALUE;

        long nearestNode = -1;

        for (Node node : nodes.values()) {

            double distance =
                    calculateDistance(
                            latitude,
                            longitude,
                            node.getLatitude(),
                            node.getLongitude()
                    );

            if (distance < minDistance) {

                minDistance = distance;

                nearestNode = node.getId();
            }
        }

        return nearestNode;
    }

    private double calculateDistance(
            double lat1,
            double lon1,
            double lat2,
            double lon2) {

        return Math.sqrt(
                Math.pow(lat2 - lat1, 2)
                        +
                Math.pow(lon2 - lon1, 2)
        );
    }
}