package com.example.ParkingLot.repository;

import com.example.ParkingLot.domain.ParkingSlot;
import com.example.ParkingLot.domain.Vehicle;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SlotRepository {
    private Map<UUID, ParkingSlot> slots = new ConcurrentHashMap<>();

    public void save(ParkingSlot parkingSlot){

    }

    public ParkingSlot findById(UUID slotId){

    }

    public List<ParkingSlot> findAvailableSlots(Vehicle.VehicleType vehicleType){

    }

    public Optional<ParkingSlot> allocateSlot(Vehicle.VehicleType vehicleType){
        return slots.values().stream()
                .filter(slot ->slot.getSlotType() ==vehicleType && !slot.isOccupied())
                .findFirst()
                .map(slot ->{
                    slot.setOccupied(true);
                    return slot;
                });
    }

    public void releaseSlot(UUID slotId){
        slots.computeIfPresent(slotId,(id,slot)->{
             slot.setOccupied(false);
             return slot;
        });
    }
}
