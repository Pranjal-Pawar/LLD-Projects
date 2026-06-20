package com.example.ParkingLot.controller;


import com.example.ParkingLot.domain.Ticket;
import com.example.ParkingLot.domain.Vehicle;
import com.example.ParkingLot.dto.EntryResult;
import com.example.ParkingLot.service.SlotService;
import com.example.ParkingLot.service.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.web.service.annotation.PostExchange;

import java.util.Optional;
import java.util.UUID;

public class EntryController {
    private TicketService ticketService;
    private SlotService slotService;

    public EntryController(TicketService ticketService , SlotService slotService){
        this.ticketService= ticketService;
        this.slotService= slotService;
        System.out.println("[CONTROLLER] EntryController initialized");
    }

    public EntryResult enterVehicle(String licensePlate, Vehicle.VehicleType vehicleType){
        System.out.println("[CONTROLLER] Vehicle entry request - License: " + licensePlate + ", Type: "+ vehicleType);

        try {
            //create vehicle
            Vehicle vehicle= new Vehicle(licensePlate,vehicleType);
            System.out.println("[CONTROLLER] Vehicle created: "+ vehicle.getId());

            //Allocate slot
            Optional<UUID> slotId= slotService.allocateSlot(vehicleType).map(slot -> slot.getId());

            if(slotId.isEmpty()){
                return new EntryResult(false,null, null,"No available slots for vehicle type: "+ vehicleType);
            }

            //Generate Ticket
            Ticket ticket= ticketService.generateTicket(vehicle,slotId.get());

            System.out.println("[CONTROLLER] Vehicle entry successful - Ticket: "+ ticket.getId() + ", slot: " + slotId.get());
            return new EntryResult(true,ticket.getId(),slotId.get(),"Entry Successful");
        }catch (Exception e){
            System.out.println("[CONTROLLER] Vehicle entry failed: "+ e.getMessage());
            return new EntryResult(false,null,null,e.getMessage());

        }


    }


}
