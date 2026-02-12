package com.example.ecommerce.exceptions;

public class InsufficientStockException extends RuntimeException{

    private String message;

    public InsufficientStockException(String message){
        this.message = message;
    }

    @Override
    public String getMessage() {
        return "Doesn't have enough stock";
    }
}
