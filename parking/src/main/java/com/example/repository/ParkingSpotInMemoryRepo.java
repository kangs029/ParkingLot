package com.example.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.example.model.ParkingSpot;
import com.example.model.VehicleType;

@Repository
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
        for(int i=0;i<12;i++){
            ParkingSpot parkingSpot;
            if(i%4==1){
                parkingSpot=new ParkingSpot(i, VehicleType.TWO_WHEELER);
            }else if(i%4==2){
                parkingSpot=new ParkingSpot(i, VehicleType.FOUR_WHEELER);
            }else{
                parkingSpot=new ParkingSpot(i, VehicleType.HEAVY);
            }
            save(i, parkingSpot);
        }
    }
    
}
