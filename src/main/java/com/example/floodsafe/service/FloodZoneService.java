package com.example.floodsafe.service;

import com.example.floodsafe.model.FloodZone;

import com.example.floodsafe.repository.FloodZoneRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

import java.util.List;

@Service
public class FloodZoneService {

    @Autowired
    private FloodZoneRepository floodZoneRepository;

    // LOAD DEFAULT FLOOD ZONES

    @PostConstruct
    public void initFloodZones() {

        // PREVENT DUPLICATE INSERTS

        if (floodZoneRepository.count() > 0) {

            return;
        }

        floodZoneRepository.save(

            new FloodZone(

                32.7767,
                74.8723,

                500,

                "HIGH"
            )
        );

        floodZoneRepository.save(

            new FloodZone(

                32.8125,
                74.9000,

                350,

                "MEDIUM"
            )
        );

        floodZoneRepository.save(

            new FloodZone(

                32.7400,
                74.8200,

                450,

                "HIGH"
            )
        );
    }

    // GET ALL FLOOD ZONES

    public List<FloodZone> getZones() {

        return floodZoneRepository.findAll();
    }

    // EXPAND FLOOD ZONES

    public void expandFloodZones() {

        List<FloodZone> zones =
                floodZoneRepository.findAll();

        for (FloodZone zone : zones) {

            // INCREASE RADIUS

            zone.setRadius(
                    zone.getRadius() + 50
            );

            // UPDATE SEVERITY

            if (zone.getRadius() > 1000) {

                zone.setSeverity("HIGH");

            } else if (
                    zone.getRadius() > 600) {

                zone.setSeverity("MEDIUM");
            }

            floodZoneRepository.save(zone);
        }
    }
}