package com.example.floodsafe.repository;

import com.example.floodsafe.model.RouteHistory;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteHistoryRepository
        extends JpaRepository<RouteHistory, Long> {
}