package com.example.model;

public class ParkingSpot {
    private int id;
    private VehicleType vehicleType;
    private boolean isFree;
    private int floor;               // new
    private int distanceFromEntry;   // simple metric for “near exit/entry”

   public ParkingSpot(int id, VehicleType vehicleType, int floor, int distanceFromEntry) {
        this.id = id;
        this.vehicleType = vehicleType;
        this.isFree = true;
        this.floor = floor;
        this.distanceFromEntry = distanceFromEntry;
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

    public int getFloor() {
        return floor;
    }

    public int getDistanceFromEntry() {
        return distanceFromEntry;
    }

    @Override
    public String toString() {
        return "ParkingSpot [id=" + id + ", vehicleType=" + vehicleType +
               ", isFree=" + isFree + ", floor=" + floor +
               ", distanceFromEntry=" + distanceFromEntry + "]";
    }
}
