package com.example.floodsafe.config;

import com.graphhopper.GraphHopper;
import com.graphhopper.config.Profile;
import com.graphhopper.util.CustomModel;
import com.graphhopper.json.Statement;

import jakarta.annotation.PostConstruct;

import org.springframework.context.annotation.Configuration;

@Configuration
public class GraphHopperConfig {

    private static GraphHopper hopper;

    @PostConstruct
    public void init() {

        hopper = new GraphHopper();

        hopper.setOSMFile(
                "osm/northern-zone-260508.osm.pbf"
        );

        hopper.setGraphHopperLocation(
                "graph-cache"
        );

        CustomModel customModel =
                new CustomModel();

        customModel.addToSpeed(
                Statement.If(
                        "true",
                        Statement.Op.LIMIT,
                        "90"
                )
        );

        Profile profile =
                new Profile("car")
                        .setCustomModel(customModel);

        hopper.setProfiles(profile);

        System.out.println(
                "Loading OSM road network..."
        );

        hopper.importOrLoad();

        System.out.println(
                "GraphHopper initialized successfully!"
        );
    }

    public static GraphHopper getHopper() {
        return hopper;
    }
}