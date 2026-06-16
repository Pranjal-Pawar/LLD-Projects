package com.example.ParkingLot.service;

import com.example.ParkingLot.domain.Ticket;
import com.example.ParkingLot.domain.Vehicle;
import com.example.ParkingLot.repository.TicketRepository;

import java.util.Optional;
import java.util.UUID;

public class TicketService {
    private TicketRepository  ticketRepositiory;

    public TicketService(TicketRepository ticketRepository){
        this.ticketRepositiory = ticketRepository;
    }

    public Ticket generateTicket(Vehicle vehicle, UUID slotId){
        System.out.println("[SERVICE] Generating ticket for vehicle: "+ vehicle.getLicensePlate());

        Ticket ticket = new Ticket(vehicle.getId(),slotId);
        ticketRepositiory.save(ticket);
        System.out.println("[SERVICE] Ticket generated successfully: "+ ticket.getId());
        return ticket;

    }

    public Optional<Ticket> getTicket(UUID ticketId){
        System.out.println("[SERVICE] Retrieving ticket: "+ticketId);
        return  ticketRepositiory.FindbyId(ticketId);

    }

    public void deactivateTicket(UUID ticketId){
        System.out.println("[SERVICE] Deactivating ticket: "+ ticketId);
        ticketRepositiory.deactivateTicket(ticketId);

    }


}
