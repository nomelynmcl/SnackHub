package com.example.snackhub.models;

public class Order {
    public String orderId;
    public String status;
    public String totalPrice;

    public Order(String orderId, String status, String totalPrice) {
        this.orderId = orderId;
        this.status = status;
        this.totalPrice = totalPrice;
    }
}