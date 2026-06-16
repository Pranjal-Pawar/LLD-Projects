package com.example.ParkingLot.adapter;

import java.util.UUID;

public interface PaymentGatewayAdapter {

    boolean pay(UUID ticketId, double amount);
}
