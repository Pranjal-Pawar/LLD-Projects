package com.example.ParkingLot.repository;

import com.example.ParkingLot.domain.Payment;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class PaymentRepository {
    private Map<UUID, Payment> payments = new ConcurrentHashMap<>();
    private Map<UUID, List<UUID>> ticketToPayments = new ConcurrentHashMap<>();

    public Payment save(Payment payment){
        payments.put(payment.getId(),payment);
        ticketToPayments.computeIfAbsent(payment.getTicketId(),k ->new ArrayList<>())
                .add(payment.getId());
        return payment;

    }

    public void update(Payment payment){
        if(payments.containsKey(payment.getId())){
            payments.put(payment.getId(),payment);
        }
    }

    public Optional<Payment> findById(UUID ticketId){

    }

    public List<Payment> findByTicketId(UUID ticketId){

    }
}
