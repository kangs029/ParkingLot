package com.example.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.model.ParkingSpot;
import com.example.model.VehicleType;

public class ParkingSpotInMemoryRepo implements ParkingSpotRepo{
    private final Map<Integer,ParkingSpot> parkingSpots=new HashMap<>();

    public ParkingSpotInMemoryRepo() {
        initializeParkingSpots();
    }

    @Override
    public List<ParkingSpot> getParkingSpots() {
        return new ArrayList<>(parkingSpots.values());
    }

    @Override
    public void save(int id, ParkingSpot parkingSpot) {
        parkingSpots.put(id,parkingSpot);
    }

    @Override
    public ParkingSpot getParkingSpot(int parkingSpotId) {
        return parkingSpots.get(parkingSpotId);
    }

    private void initializeParkingSpots() {
    int id = 0;
    for (int floor = 1; floor <= 3; floor++) {
        for (int i = 0; i < 4; i++) {
            VehicleType type = switch (i) {
                case 1 -> VehicleType.TWO_WHEELER;
                case 2 -> VehicleType.FOUR_WHEELER;
                default -> VehicleType.HEAVY;
            };
            int distanceFromEntry = (i + 1) * 10; // dummy values
            ParkingSpot spot = new ParkingSpot(id, type, floor, distanceFromEntry);
            save(id, spot);
            id++;
        }
    }
}
    
}
