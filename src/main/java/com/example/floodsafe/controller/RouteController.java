package com.example.floodsafe.controller;

import com.example.floodsafe.dto.MultiRouteResponse;
import com.example.floodsafe.dto.RouteOption;
import com.example.floodsafe.dto.RouteRequest;

import com.example.floodsafe.service.MultiRouteService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/routes")

@CrossOrigin("*")

public class RouteController {

    @Autowired
    private MultiRouteService multiRouteService;

    @PostMapping("/all")
    public MultiRouteResponse getAllRoutes(

            @RequestBody
            RouteRequest request) {

        List<RouteOption> routes =

                multiRouteService.generateRoutes(

                        request.getSource().getLatitude(),
                        request.getSource().getLongitude(),

                        request.getDestination().getLatitude(),
                        request.getDestination().getLongitude()
                );

        return new MultiRouteResponse(routes);
    }
}