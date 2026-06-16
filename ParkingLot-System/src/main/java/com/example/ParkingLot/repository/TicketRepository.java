package com.example.ParkingLot.repository;

import com.example.ParkingLot.domain.Ticket;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TicketRepository {
    private Map<UUID, Ticket> tickets= new ConcurrentHashMap<>();

    public Ticket save(Ticket ticket){
        tickets.put(ticket.getId(),ticket);
        return ticket;

    }

    public Optional<Ticket> FindbyId(UUID ticketId){
        return Optional.ofNullable(tickets.get(ticketId));

    }

    public List<Ticket> findActiveTickets(){

    }

    public void deactivateTicket (UUID ticketId){
        tickets.computeIfPresent(ticketId,(id,ticket) ->{
            ticket.deactivate();
            return ticket;
        });

    }

    public void clear(){
       tickets.clear();
    }


}
