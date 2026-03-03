package com.example.service;

import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

import com.example.model.ParkingSpot;
import com.example.model.Ticket;
import com.example.model.Vehicle;
import com.example.repository.ParkingSpotRepo;
import com.example.repository.TicketRepo;
import com.example.service.pricing.PricingStrategy;
import com.example.service.spotselection.SpotSelectionStrategy;

public class ParkingLot {
    private final ParkingSpotRepo parkingSpotRepo;
    private final TicketRepo ticketRepo;
    private final PricingStrategy pricingStrategy;
    private final SpotSelectionStrategy spotSelectionStrategy;

    public ParkingLot(ParkingSpotRepo parkingSpotRepo, TicketRepo ticketRepo,PricingStrategy pricingStrategy,SpotSelectionStrategy spotSelectionStrategy) {
        this.parkingSpotRepo = parkingSpotRepo;
        this.ticketRepo = ticketRepo;
        this.pricingStrategy = pricingStrategy;
        this.spotSelectionStrategy=spotSelectionStrategy;
    }

    public ParkingSpot findParkingSpot(Vehicle vehicle){
        List<ParkingSpot> spots = parkingSpotRepo.getParkingSpots();
        return spotSelectionStrategy.selectSpot(spots, vehicle);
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
