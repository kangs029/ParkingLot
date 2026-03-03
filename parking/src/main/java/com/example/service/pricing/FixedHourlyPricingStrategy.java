package com.example.service.pricing;

import java.time.Duration;

import com.example.model.VehicleType;

public class FixedHourlyPricingStrategy implements PricingStrategy {

    @Override
    public double calculatePrice(VehicleType vehicleType, Duration duration) {
        long minutes = duration.toMinutes();
        long hours = minutes/60 ;
        if(minutes % 60 != 0) hours+=1;
        
        double rate = switch (vehicleType) {
            case TWO_WHEELER -> 10.0;
            case FOUR_WHEELER -> 20.0;
            case HEAVY -> 30.0;
        };

        return rate * hours;
    }
}

