package com.example.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.example.model.Ticket;

@Repository
public class TicketInMemoryRepo implements TicketRepo{
    private int idCounter = 1;
    private final Map<Integer,Ticket> tickets=new HashMap<>();

    @Override
    public int generateId() {
        return idCounter++;
    }

    @Override
    public List<Ticket> getTickets() {
        return new ArrayList<>(tickets.values());
    }

    @Override
    public void addTicket(Ticket ticket){
        tickets.put(ticket.getId(),ticket);
    }
    
    public Ticket getTicket(int id){
        return tickets.get(id);
    }
}
