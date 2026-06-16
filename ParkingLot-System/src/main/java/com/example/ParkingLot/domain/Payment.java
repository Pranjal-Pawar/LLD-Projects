package com.example.ParkingLot.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class Payment {
    private UUID id;
    private UUID ticketId;
    private double amount;
    private PaymentGateWay gateWay;
    private PaymentStatus status;

    public enum PaymentGateWay {
        RAZORPAY, STRIPE
    }

    public enum PaymentStatus{
        PENDING, SUCCESS, FAILED
    }

    public Payment(UUID ticketId, double amount, PaymentGateWay gateWay){
        this.id= UUID.randomUUID();
        this.ticketId=ticketId;
        this.amount= amount;
        this.gateWay= gateWay;
        this.status= PaymentStatus.PENDING;
    }

    public void markAsSuccess(){
        this.status = PaymentStatus.SUCCESS;
    }

    public void markAsFailed(){
        this.status =PaymentStatus.FAILED;
    }

    // Getters and Setters

    public UUID getId(){
        return id;
    }

    public UUID getTicketId() {
        return ticketId;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentGateWay getGateWay() {
        return gateWay;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", ticketId=" + ticketId +
                ", amount=" + amount +
                ", gateway=" + gateWay +
                ", status=" + status +
                '}';
    }
}
