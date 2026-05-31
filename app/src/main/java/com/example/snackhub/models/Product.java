package com.example.snackhub.models;

public class Product {

    public String name;
    public String price;
    public int imageResource;

    public Product() {}

    public Product(String name, String price, int imageResource) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
    }
}