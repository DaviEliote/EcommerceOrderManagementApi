package com.example.ecommerce.controller;


import com.example.ecommerce.dto.OrderDTO;
import com.example.ecommerce.dto.OrderItemDTO;
import com.example.ecommerce.entity.Orders;
import com.example.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RequestMapping
@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    public ResponseEntity getAll(){

        return ResponseEntity.status(HttpStatus.OK).body(orderService.getAll());
    }

    @PostMapping("/orders")
    public ResponseEntity save(@RequestBody OrderDTO orderDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.save(orderDTO));
    }

    @PatchMapping("/orders/{id}/status")
    public ResponseEntity updateStatus(@PathVariable UUID id,
                                       @RequestBody OrderDTO orderDTO){

        orderService.updateStatus(id, orderDTO);
        return ResponseEntity.status(HttpStatus.OK).build();

    }
    @GetMapping("/reports/sales-today")
    public Map<String, Double> getTotalSales(){

        return orderService.getTodaySales();
    }

}
