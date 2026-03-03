package com.example.repository;

import java.util.List;

import com.example.model.Ticket;

public interface TicketRepo {
    int generateId();
    List<Ticket> getTickets();
    void addTicket(Ticket ticket);
    Ticket getTicket(int id);
}
