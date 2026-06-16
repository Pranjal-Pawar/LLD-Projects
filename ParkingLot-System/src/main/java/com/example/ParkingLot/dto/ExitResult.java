package com.example.ParkingLot.dto;

import java.util.UUID;

public class ExitResult {
    private final boolean success;
    private final UUID receiptId;
    private final double fees;
    private final String message;

    public ExitResult (boolean success ,UUID receiptId, double fees, String message){
        this.success=success;
        this.receiptId=receiptId;
        this.fees=fees;
        this.message=message;
    }

    public boolean isSuccess() {
        return success;
    }

    public UUID getReceiptId() {
        return receiptId;
    }

    public double getFees() {
        return fees;
    }

    public String getMessage() {
        return message;
    }
}
