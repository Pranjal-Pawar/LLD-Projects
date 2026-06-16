package com.example.ParkingLot.service;

import com.example.ParkingLot.domain.PricingRule;
import com.example.ParkingLot.domain.Vehicle;

import java.util.Map;

public class AdminService {
    private FloorRepository floorRepository;
    private SlotRepository slotRepository;
    private PricingRuleRepository pricingRuleRepository;

    public AdminService(FloorRepository floorRepository , SlotRepository slotRepository, PricingRuleRepository pricingRuleRepository){
        this.floorRepository=floorRepository;
        this.slotRepository=slotRepository;
        this.pricingRuleRepository=pricingRuleRepository;
        System.out.println("[SERVICE] AdminService initialized");
    }

    public void initializeParkingLot(){

    }

    private void addFloor(int floorNumber){

    }

    private void addSlotsToFloor(int floorNumber, Vehicle.VehicleType slotType, int count){

    }

    private void initializeDefaultPricingRules(){

    }

    public void addFloorPublic(int floorNumber){

    }

    public void addSlotsToFloorPublic(int floorNumber, Vehicle.VehicleType slotType, int count){

    }

    public void updatePricingRule(Vehicle.VehicleType vehicleType, double ratePerHour,double flatRate){

    }

    public void updateFlatPricing(Vehicle.VehicleType vehicleType, double flatRate){

    }

    public void updateHourlyPricing(Vehicle.VehicleType vehicleType, double ratePerHour){

    }

    public void addPricingRule(PricingRule rule){

    }

    public Map<String, Object> getParkingStatus(){

    }





}
