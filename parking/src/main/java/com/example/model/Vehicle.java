package com.example.model;

public class Vehicle {
    private int id;
    private VehicleType type;
    public Vehicle(int id, VehicleType type) {
        this.id = id;
        this.type = type;
    }
    public int getId() {
        return id;
    }
    public VehicleType getType() {
        return type;
    }
    
}
