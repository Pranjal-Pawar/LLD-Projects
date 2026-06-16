package com.example.ParkingLot.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class PricingRule {
    private UUID id;
    private Vehicle.VehicleType vehicleType;
    private double ratePerHour;
    private double flatRate;
    private RuleType ruleType;

    public enum RuleType{
        FLAT, HOURLY
    }

    public PricingRule(Vehicle.VehicleType vehicleType, double ratePerHour, double flatRate,RuleType ruleType){
        this.id=UUID.randomUUID();
        this.vehicleType=vehicleType;
        this.ratePerHour=ratePerHour;
        this.flatRate=flatRate;
        this.ruleType=ruleType;
    }

    public void updateRates(double ratePerHour , double flatRate){
        this.ratePerHour=ratePerHour;
        this.flatRate=flatRate;
    }

    public void updateFlatRate(double flatRate){
        this.flatRate=flatRate;
    }

    public void updateRatePerHour(double ratePerHour){
        this.ratePerHour=ratePerHour;
    }

    //Getters and Setters

    public UUID getId() {
        return id;
    }

    public Vehicle.VehicleType getVehicleType() {
        return vehicleType;
    }

    public double getRatePerHour() {
        return ratePerHour;
    }

    public double getFlatRate() {
        return flatRate;
    }

    @Override
    public String toString() {
        return "PricingRule{" +
                "id=" + id +
                ", vehicleType=" + vehicleType +
                ", ratePerHour=" + ratePerHour +
                ", flatRate=" + flatRate +
                '}';
    }
}
