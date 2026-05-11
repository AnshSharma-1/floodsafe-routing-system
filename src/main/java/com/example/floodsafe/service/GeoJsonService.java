package com.example.floodsafe.service;

import com.example.floodsafe.dto.geojson.*;

import com.example.floodsafe.model.Edge;
import com.example.floodsafe.model.Node;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GeoJsonService {

    @Autowired
    private GraphService graphService;

    public GeoJsonResponse generateRouteGeoJson(
            List<Long> path) {

        List<GeoJsonFeature> features =
                new ArrayList<>();

        for (int i = 0;
             i < path.size() - 1;
             i++) {

            long current = path.get(i);

            long next = path.get(i + 1);

            Node sourceNode =
                    graphService.getNode(current);

            Node destinationNode =
                    graphService.getNode(next);

            Edge matchedEdge = null;

            for (Edge edge :
                    graphService.getNeighbors(current)) {

                if (edge.getDestination() == next) {

                    matchedEdge = edge;
                    break;
                }
            }

            if (matchedEdge == null) {
                continue;
            }

            List<List<Double>> coordinates =
                    new ArrayList<>();

            coordinates.add(
                    Arrays.asList(
                            sourceNode.getLongitude(),
                            sourceNode.getLatitude()
                    )
            );

            coordinates.add(
                    Arrays.asList(
                            destinationNode.getLongitude(),
                            destinationNode.getLatitude()
                    )
            );

            GeoJsonGeometry geometry =
                    new GeoJsonGeometry(
                            "LineString",
                            coordinates
                    );

            Map<String, Object> properties =
                    new HashMap<>();

            properties.put(
                    "length",
                    matchedEdge.getLength()
            );

            properties.put(
                    "riskScore",
                    matchedEdge.getRiskScore()
            );

            properties.put(
                    "blocked",
                    matchedEdge.isBlocked()
            );

            GeoJsonFeature feature =
                    new GeoJsonFeature(
                            "Feature",
                            geometry,
                            properties
                    );

            features.add(feature);
        }

        return new GeoJsonResponse(
                "FeatureCollection",
                features
        );
    }
}