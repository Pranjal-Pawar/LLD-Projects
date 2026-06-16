package com.example.ParkingLot.controller;

import com.example.ParkingLot.domain.Vehicle;
import com.example.ParkingLot.service.AdminService;

import java.util.Map;
import java.util.Objects;

public class AdminController {
    private AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService=adminService;
    }

    public void initializeParkingLot(){

    }

    public void addFloor(int FloorNumber){

    }

    public void addSlotsToFloor(int FloorNumber, Vehicle.VehicleType slotType,int count){

    }

    public void updatePricingRule(Vehicle.VehicleType vehicleType, double ratePerHour, double flatRate){


    }

    public void updateFlatPricing(Vehicle.VehicleType vehicleType , double flatRate){

    }

    public void updateHourlyPricing(Vehicle.VehicleType vehicleType, double ratePerHour){

    }

    public void addPricingRule(){

    }

    public Map<String, Object> getParkingStatus(){

    }
}
