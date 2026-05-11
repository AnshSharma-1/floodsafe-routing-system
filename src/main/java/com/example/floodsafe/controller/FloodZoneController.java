package com.example.floodsafe.controller;

import com.example.floodsafe.model.FloodZone;

import com.example.floodsafe.service.FloodZoneService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/flood")

@CrossOrigin("*")

public class FloodZoneController {

    @Autowired
    private FloodZoneService floodZoneService;

    @GetMapping("/zones")
    public List<FloodZone> getFloodZones() {

        return floodZoneService.getZones();
    }

    @PostMapping("/expand")
public String expandFloods() {

    floodZoneService.expandFloodZones();

    return "Flood zones expanded";
}
}