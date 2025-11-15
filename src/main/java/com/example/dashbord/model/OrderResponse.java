package com.example.dashbord.model;

public class OrderResponse {
    private String orderId;
    private String key;

    public OrderResponse(String orderId, String key) {
        this.orderId = orderId;
        this.key = key;
    }
    public String getOrderId() { return orderId; }
    public String getKey() { return key; }
}

