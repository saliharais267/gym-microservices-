package com.gym.subscription.model;

public class Subscription {
    private Long id;
    private Long clientId;
    private String planName;
    private double price;
    private String status;

    public Subscription() {}

    public Subscription(Long id, Long clientId, String planName, double price, String status) {
        this.id = id;
        this.clientId = clientId;
        this.planName = planName;
        this.price = price;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}