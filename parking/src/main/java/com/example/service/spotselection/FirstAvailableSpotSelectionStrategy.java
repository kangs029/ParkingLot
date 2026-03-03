package com.example.service.spotselection;

import java.util.List;

import com.example.model.ParkingSpot;
import com.example.model.Vehicle;

public class FirstAvailableSpotSelectionStrategy implements SpotSelectionStrategy {
    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> spots, Vehicle vehicle) {
        for (ParkingSpot spot : spots) {
            if (spot.isFree() && spot.getVehicleType() == vehicle.getType()) {
                return spot;
            }
        }
        return null;
    }
}
