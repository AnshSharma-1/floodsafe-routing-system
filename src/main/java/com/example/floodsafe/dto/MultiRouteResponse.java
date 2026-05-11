package com.example.floodsafe.dto;

import java.util.List;

public class MultiRouteResponse {

    private List<RouteOption> routes;

    public MultiRouteResponse(
            List<RouteOption> routes) {

        this.routes = routes;
    }

    public List<RouteOption> getRoutes() {
        return routes;
    }
}