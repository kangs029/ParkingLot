package com.example.model;

public class ParkingSpot {
    private int id;
    private VehicleType vehicleType;
    private boolean isFree;

    public ParkingSpot(int id, VehicleType vehicleType) {
        this.id = id;
        this.vehicleType = vehicleType;
        this.isFree=true;
    }

    public int getId() {
        return id;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public boolean isFree() {
        return isFree;
    }

    public void setFree(boolean isFree) {
        this.isFree = isFree;
    }

    @Override
    public String toString() {
        return "ParkingSpot [id=" + id + ", vehicleType=" + vehicleType + ", isFree=" + isFree + "]";
    }
}
