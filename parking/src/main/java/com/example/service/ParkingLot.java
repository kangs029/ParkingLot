package com.example.service;

import java.time.Duration;
import java.time.LocalTime;

import com.example.model.ParkingSpot;
import com.example.model.Ticket;
import com.example.model.Vehicle;
import com.example.model.VehicleType;
import com.example.repository.ParkingSpotRepo;
import com.example.repository.TicketRepo;
import com.example.service.pricing.PricingStrategy;

public class ParkingLot {
    private final ParkingSpotRepo parkingSpotRepo;
    private final TicketRepo ticketRepo;
    private final PricingStrategy pricingStrategy;

    public ParkingLot(ParkingSpotRepo parkingSpotRepo, TicketRepo ticketRepo,PricingStrategy pricingStrategy) {
        this.parkingSpotRepo = parkingSpotRepo;
        this.ticketRepo = ticketRepo;
        this.pricingStrategy = pricingStrategy;
    }

    public ParkingSpot findParkingSpot(Vehicle vehicle){
        for(ParkingSpot parkingSpot: parkingSpotRepo.getParkingSpots()){
            if(parkingSpot.isFree() && parkingSpot.getVehicleType() == vehicle.getType()){
                return parkingSpot;
            }
        }
        return null;
    }

    public Ticket generateTicket(ParkingSpot parkingSpot, Vehicle vehicle){
        if (parkingSpot == null || !parkingSpot.isFree()) {
            throw new IllegalArgumentException("No valid free parking spot available");
        }

        parkingSpot.setFree(false);
        parkingSpotRepo.save(parkingSpot.getId(),parkingSpot);

        int ticketId = ticketRepo.generateId();
        Ticket ticket = new Ticket(ticketId, vehicle.getId(), parkingSpot.getId(), LocalTime.now(),vehicle.getType());
        ticketRepo.addTicket(ticket);
        return ticket;
    }

    public double generateBill(int ticketId){
        Ticket ticket=ticketRepo.getTicket(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket id: " + ticketId);
        }

        Duration duration = Duration.between(ticket.getEntryTime(),LocalTime.now());

        return pricingStrategy.calculatePrice(ticket.getVehicleType(), duration);
    }

    public void vacateParkingSpot(int ticketId){
        Ticket ticket=ticketRepo.getTicket(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket id: " + ticketId);
        }

        int parkingSpotId= ticket.getParkingSpotId();
        ParkingSpot parkingSpot=parkingSpotRepo.getParkingSpot(parkingSpotId);
        if (parkingSpot == null) {
            throw new IllegalStateException("Parking spot not found for id: " + parkingSpotId);
        }

        parkingSpot.setFree(true);
        parkingSpotRepo.save(parkingSpotId,parkingSpot);
    }

}
