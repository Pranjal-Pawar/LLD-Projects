package com.example.ParkingLot.repository;

import com.example.ParkingLot.domain.Floor;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class FloorRepository {
    private Map<UUID , Floor> floors = new ConcurrentHashMap<>();
    private Map<Integer, UUID> floorNumberToId = new ConcurrentHashMap<>();

    public void save(Floor floor){

    }

    public Optional<Floor> findByFloorNumber(int floorNumber){

    }

    public void findById(UUID floorId){

    }



}
