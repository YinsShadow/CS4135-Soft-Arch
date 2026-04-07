package com.example.payment_service.model;

public class Fine {
    private String fineId;
    private double amount;
    private String status; // e.g., "UNPAID", "PAID"

    public Fine(String fineId, double amount, String status) {
        this.fineId = fineId;
        this.amount = amount;
        this.status = status;
    }

    // Getters and Setters
    public String getFineId() { return fineId; }
    public void setFineId(String fineId) { this.fineId = fineId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}