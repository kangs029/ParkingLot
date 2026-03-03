package com.example.repository;

import java.util.List;

import com.example.model.ParkingSpot;

public interface ParkingSpotRepo {
    List<ParkingSpot> getParkingSpots();
    void save(int id, ParkingSpot parkingSpot);
    ParkingSpot getParkingSpot(int parkingSpotId);
}
