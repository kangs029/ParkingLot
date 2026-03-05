package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Ticket;
import com.example.model.Vehicle;
import com.example.service.ParkingLot;

@RestController
@RequestMapping("/api")
public class EntryExitAPI {
    private final ParkingLot parkingLot;
    public EntryExitAPI(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    @GetMapping("/tickets")
    public Ticket getTicket(@RequestBody Vehicle vehicle){
        Ticket ticket=parkingLot.entry(vehicle);
        return ticket;
    }

    @GetMapping("/tickets/{ticketId}/exit")
    public double getBill(@PathVariable int ticketId){
        double bill=parkingLot.exit(ticketId);
        return bill;
    }
}
