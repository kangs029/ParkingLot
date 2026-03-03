package com.example.model;

import java.time.LocalTime;

public class Ticket {
    private int id;
    private int vehicleId;
    private int parkingSpotId;
    private LocalTime entryTime;
    private VehicleType vehicleType;
    public Ticket(int id, int vehicleId, int parkingSpotId, LocalTime entryTime,VehicleType vehicleType) {
        this.id = id;
        this.vehicleId = vehicleId;
        this.parkingSpotId = parkingSpotId;
        this.entryTime = entryTime;
        this.vehicleType=vehicleType;
    }
    public int getId() {
        return id;
    }
    public int getVehicleId() {
        return vehicleId;
    }
    public int getParkingSpotId() {
        return parkingSpotId;
    }
    public LocalTime getEntryTime() {
        return entryTime;
    }
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    @Override
    public String toString() {
        return "Ticket [id=" + id + ", vehicleId=" + vehicleId + ", parkingSpotId=" + parkingSpotId + ", entryTime="
                + entryTime + ", vehicleType=" + vehicleType + "]";
    }
}
