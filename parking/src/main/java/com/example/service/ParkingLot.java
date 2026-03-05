package com.example.service;

import java.time.Duration;
import java.time.LocalTime;

import org.springframework.stereotype.Service;

import com.example.model.ParkingSpot;
import com.example.model.Ticket;
import com.example.model.Vehicle;
import com.example.model.VehicleType;
import com.example.repository.ParkingSpotRepo;
import com.example.repository.TicketRepo;

@Service
public class ParkingLot {
    private final ParkingSpotRepo parkingSpotRepo;
    private final TicketRepo ticketRepo;
    public ParkingLot(ParkingSpotRepo parkingSpotRepo, TicketRepo ticketRepo) {
        this.parkingSpotRepo=parkingSpotRepo;
        this.ticketRepo=ticketRepo; 
    }

    public Ticket entry(Vehicle vehicle){
        if(vehicle==null){
            throw new IllegalArgumentException("vehicle is not valid");
        }
        ParkingSpot parkingSpot=findParkingSpot(vehicle);

        if (parkingSpot == null || !parkingSpot.isFree()) {
            throw new IllegalArgumentException("No valid free parking spot available");
        }
        return generateTicket(parkingSpot, vehicle);
    }

    public double exit(int ticketId){
        double bill=generateBill(ticketId);
        vacateParkingSpot(ticketId);
        return bill;
    }

    //private methods
    private ParkingSpot findParkingSpot(Vehicle vehicle){
        for(ParkingSpot parkingSpot: parkingSpotRepo.getParkingSpots()){
            if(parkingSpot.isFree() && parkingSpot.getVehicleType() == vehicle.getType()){
                return parkingSpot;
            }
        }
        return null;
    }

    private Ticket generateTicket(ParkingSpot parkingSpot, Vehicle vehicle){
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

    private double generateBill(int ticketId){
        Ticket ticket=ticketRepo.getTicket(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid ticket id: " + ticketId);
        }

        Duration duration = Duration.between(ticket.getEntryTime(),LocalTime.now());
        long hours=duration.toSeconds();

        // long minutes = duration.toMinutes();
        // long hours = minutes/60 ;
        // if(minutes % 60 != 0) hours+=1;
        
        double rate = getRateByVehicleType(ticket.getVehicleType());
        return rate*hours;
    }

    private void vacateParkingSpot(int ticketId){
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

    private double getRateByVehicleType(VehicleType vehicleType) {
        return switch (vehicleType) {
            case TWO_WHEELER -> 10.0;
            case FOUR_WHEELER -> 20.0;
            case HEAVY -> 30.0;
        };
    }

}
