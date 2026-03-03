package com.example.service.pricing;

import java.time.Duration;

import com.example.model.VehicleType;

public interface PricingStrategy {
    double calculatePrice(VehicleType vehicleType, Duration duration);
}
