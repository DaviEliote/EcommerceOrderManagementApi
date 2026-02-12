package com.example.ecommerce.dto;

import com.example.ecommerce.entity.OrderItem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


public class OrderDTO {


    private UUID id;

    private LocalDateTime createdAt;


    private OrderStatus status ;


    private List<OrderItemDTO> orderItems = new ArrayList<>();


    public OrderDTO() {
    }

    public <E> OrderDTO(List<E> itemDTO) {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime setCreatedAt(LocalDateTime createdAt) {
        return this.createdAt = createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {

        this.status = status;
    }

    public List<OrderItemDTO> getOrderItems() {
        return this.orderItems;
    }

    public void setOrderItems(List<OrderItemDTO> orderItems) {

        this.orderItems = orderItems;
    }

    public OrderDTO(UUID id, LocalDateTime createdAt, OrderStatus status, List<OrderItemDTO> orderItems) {
        this.id = id;
        this.createdAt = createdAt;
        this.status = status;
        this.orderItems = orderItems;
    }

}
