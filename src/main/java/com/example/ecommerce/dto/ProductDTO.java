package com.example.ecommerce.dto;

import java.util.UUID;

public class ProductDTO {

    private UUID id;

    private String name;

    private double price;

    private int stock;

    public String getName() {
        return name;
    }

    public ProductDTO(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public ProductDTO() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
