package com.example.ParkingLot.adapter;

import java.util.Random;
import java.util.UUID;

public class RazorpayAdapter implements PaymentGatewayAdapter{

    @Override
    public boolean pay(UUID ticketId, double amount) {
        //Simulate Payment processing
        System.out.println("[ADAPTER] RazerpayAdapter processing payment for ticket: "+ticketId +" amount: " + amount);

        //Simulates 90% success rate

        Random random = new Random();
        boolean success = random.nextDouble() < 0.9;

        System.out.println("[ADAPTER] RazorpayAdapter payment result: " +(success? "SUCCESS": "FAILED"));
        return success;

    }
}
