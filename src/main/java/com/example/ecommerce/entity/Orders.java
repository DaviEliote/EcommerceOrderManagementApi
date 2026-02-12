package com.example.ecommerce.entity;

import com.example.ecommerce.dto.OrderStatus;
import com.example.ecommerce.repository.OrderRepository;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

@Entity
@Table
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)

    private UUID id;

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private OrderStatus status ;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @NotNull
    private List<OrderItem> orderItems = new ArrayList<>();



    public Orders(UUID id, LocalDateTime createdAt, OrderStatus status, List<OrderItem> orderItems) {
        this.id = id;
        this.createdAt = createdAt;
        this.status = status;
        this.orderItems = orderItems;
    }

    public Orders() {

    }

    public <E> Orders(List<E> itemDTO) {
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

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }


    public void addOrderItem(OrderItem item) {
        this.orderItems.add(item);
        item.setOrder(this); // Garante a vinculação bidirecional
    }

}
