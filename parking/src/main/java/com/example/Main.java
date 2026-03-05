package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// import com.example.model.Ticket;
// import com.example.model.Vehicle;
// import com.example.model.VehicleType;
// import com.example.repository.ParkingSpotInMemoryRepo;
// import com.example.repository.TicketInMemoryRepo;
// import com.example.service.ParkingLot;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        // ParkingSpotInMemoryRepo parkingSpotRepo = new ParkingSpotInMemoryRepo();
        // TicketInMemoryRepo ticketRepo = new TicketInMemoryRepo();
        // ParkingLot parkingLot = new ParkingLot(parkingSpotRepo,ticketRepo);

        // Vehicle v1=new Vehicle(1, VehicleType.TWO_WHEELER);

        // //entry
        // Ticket ticket =parkingLot.entry(v1);
        // System.out.println(ticket);


        // //exit
        // Double bill = parkingLot.exit(ticket.getId());
        // System.out.println("Bill: " + bill);

        SpringApplication.run(Main.class, args);
    }
}