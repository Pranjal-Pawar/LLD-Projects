package com.example.ParkingLot.repository;

import com.example.ParkingLot.domain.PricingRule;
import com.example.ParkingLot.domain.Vehicle;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PricingRuleRepository {
    private Map<UUID, PricingRule> rules = new ConcurrentHashMap<>();
    private Map<Vehicle.VehicleType, UUID> vehicleTypeToRule = new ConcurrentHashMap<>();

    public PricingRule save(PricingRule rule){

    }

    public Optional<PricingRule> findByID(UUID ruleId){

    }

    public Optional<PricingRule> findByVehicleType(Vehicle.VehicleType vehicleType){

    }



}
