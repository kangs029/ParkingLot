package com.example.service.spotselection;

import java.util.List;

import com.example.model.ParkingSpot;
import com.example.model.Vehicle;

public interface SpotSelectionStrategy {
    ParkingSpot selectSpot(List<ParkingSpot> spots, Vehicle vehicle);
}
