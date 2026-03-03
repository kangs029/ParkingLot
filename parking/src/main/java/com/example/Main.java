package com.example;

import com.example.model.ParkingSpot;
import com.example.model.Ticket;
import com.example.model.Vehicle;
import com.example.model.VehicleType;
import com.example.repository.ParkingSpotInMemoryRepo;
import com.example.repository.TicketInMemoryRepo;
import com.example.service.ParkingLot;
import com.example.service.pricing.FixedHourlyPricingStrategy;
import com.example.service.pricing.PricingStrategy;
import com.example.service.spotselection.FirstAvailableSpotSelectionStrategy;
import com.example.service.spotselection.SpotSelectionStrategy;

public class Main {
    public static void main(String[] args) {
        ParkingSpotInMemoryRepo parkingSpotRepo = new ParkingSpotInMemoryRepo();
        TicketInMemoryRepo ticketRepo = new TicketInMemoryRepo();
        PricingStrategy pricingStrategy = new FixedHourlyPricingStrategy();
        SpotSelectionStrategy spotSelection = new FirstAvailableSpotSelectionStrategy();
        
        ParkingLot parkingLot = new ParkingLot(parkingSpotRepo, ticketRepo, pricingStrategy, spotSelection);

        Vehicle v1=new Vehicle(1, VehicleType.TWO_WHEELER);

        //1.Find parking spot for a vehicle
        ParkingSpot parkingSpot=parkingLot.findParkingSpot(v1);
        if (parkingSpot == null) {
            System.out.println("No parking spot available");
            return;
        }
        System.out.println(parkingSpot);

        //2. Generate a ticket for the vehicle with the parkingSpot
        Ticket ticket = parkingLot.generateTicket(parkingSpot,v1);
        System.out.println(ticket);


        //3. Get Bill details during exit by showing ticketId
        Double bill = parkingLot.generateBill(ticket.getId());
        System.out.println("Bill: " + bill);

        //4. vacate the parking after the vehicle exit (after bill)
        parkingLot.vacateParkingSpot(ticket.getId());
        System.out.println();
    }
}