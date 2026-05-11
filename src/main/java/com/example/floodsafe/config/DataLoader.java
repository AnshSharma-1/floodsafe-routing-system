package com.example.floodsafe.config;

import com.example.floodsafe.model.Edge;
import com.example.floodsafe.model.Node;

import com.example.floodsafe.service.GraphService;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;

import java.util.List;

@Component
public class DataLoader {

    @Autowired
    private GraphService graphService;

    private final ObjectMapper objectMapper =
            new ObjectMapper();

    @PostConstruct
    public void loadGraph() {

        try {

            // LOAD NODES

            InputStream nodeStream =
                    new ClassPathResource(
                            "data/nodes.json"
                    ).getInputStream();

            List<Node> nodes =
                    objectMapper.readValue(
                            nodeStream,
                            new TypeReference<List<Node>>() {}
                    );

            for (Node node : nodes) {

                graphService.addNode(node);
            }

            // LOAD EDGES

            InputStream edgeStream =
                    new ClassPathResource(
                            "data/roads.json"
                    ).getInputStream();

            List<Edge> edges =
                    objectMapper.readValue(
                            edgeStream,
                            new TypeReference<List<Edge>>() {}
                    );

            for (Edge edge : edges) {

                addBidirectionalEdge(edge);
            }

            System.out.println(
                    "Graph loaded from JSON successfully!"
            );

            System.out.println(
                    "Nodes Loaded: "
                            + nodes.size()
            );

            System.out.println(
                    "Edges Loaded: "
                            + edges.size()
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private void addBidirectionalEdge(
            Edge edge) {

        graphService.addEdge(
                edge
        );

        graphService.addEdge(
                new Edge(
                        edge.getDestination(),
                        edge.getSource(),
                        edge.getLength(),
                        edge.getRiskScore(),
                        edge.isBlocked()
                )
        );
    }
}