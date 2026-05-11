package com.example.floodsafe.repository;

import com.example.floodsafe.model.FloodZone;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FloodZoneRepository
        extends JpaRepository<FloodZone, Long> {
}