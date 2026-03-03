package com.example.service.spotselection;

import java.util.Collections;
import java.util.List;

import com.example.model.ParkingSpot;
import com.example.model.Vehicle;

public class RandomSpotSelectionStrategy implements SpotSelectionStrategy {
    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> spots, Vehicle vehicle) {
        List<ParkingSpot> shuffled = spots.stream()
                .filter(s -> s.isFree() && s.getVehicleType() == vehicle.getType())
                .toList();
        if (shuffled.isEmpty()) {
            return null;
        }
        Collections.shuffle(shuffled);
        return shuffled.get(0);
    }
}
