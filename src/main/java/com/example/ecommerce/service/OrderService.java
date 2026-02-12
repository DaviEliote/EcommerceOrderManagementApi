package com.example.ecommerce.service;


import com.example.ecommerce.dto.OrderDTO;
import com.example.ecommerce.dto.OrderItemDTO;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Orders;
import com.example.ecommerce.entity.OrderItem;
import com.example.ecommerce.dto.OrderStatus;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exceptions.InsufficientStockException;
import com.example.ecommerce.repository.OrderItemRepository;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.error.Error;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;

import static com.example.ecommerce.dto.OrderStatus.*;

@Service
public class OrderService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductService productService;


    @Autowired
    private OrderItemRepository  ordemItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    public List<Orders> getAll(){

        return orderRepository.findAll();
    }


    public Orders save(OrderDTO request){

        final Orders order = new Orders();
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);


        for (OrderItemDTO itemDto : request.getOrderItems()) {



            var product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
            System.out.println("Estoque atual: " + product.getStock() + " | Pedido: " + itemDto.getQuantity()); // PRINT 3

            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setQuantity(itemDto.getQuantity());
            item.setUnitPrice(product.getPrice());
            item.setTotalPrice(product.getPrice() * itemDto.getQuantity());


            // --- O PASSO MAIS IMPORTANTE ---
            item.setOrder(order); // Vincula o filho ao pai
            order.getOrderItems().add(item); // Adiciona o filho na lista do pai
            order.addOrderItem(item);
            productService.update(item.getProductId(), new ProductDTO(product.getName(), product.getPrice(), product.setStockint(product.getStock()) - itemDto.getQuantity()));
            // -------------------------------
        }


        return orderRepository.save(order);

}

    public void updateStatus(UUID id, OrderDTO orderDTO){


        Orders order = orderRepository.findById(id).orElseThrow();
        if (order.getStatus().equals(SHIPPED) || order.getStatus().equals(CANCELLED) && orderDTO.getStatus().equals(PENDING)){
         throw new RuntimeException("You can't set the status to PENDING after shipped or canceled");

    }
        order.setStatus(orderDTO.getStatus());
        orderRepository.save(order);

}

public Map<String,Double> getTodaySales(){

    Map<String, Double> relatory = new HashMap<>();

    LocalDate today = LocalDate.now();

    Double qtdOrders = (double) orderRepository.findAll().stream().flatMapToInt(orders -> orders.getOrderItems().stream().mapToInt(qtd -> qtd.getQuantity())).sum();

    Double total = orderRepository.findAll().
            stream()
            .filter(order -> order.getCreatedAt().toLocalDate().equals(today))
            // enter at every order and get the items
            .flatMapToDouble(order -> order.getOrderItems().
                    stream()
                    //  Maps: transform every item in their total price (Qtd * Price)
                    .mapToDouble(item -> item.getQuantity() * item.getUnitPrice()))
            //  Sum: accumulate all prices found
            .sum();

    relatory.put("Quantity sold", qtdOrders);
    relatory.put("Total sold Today", total);

    return relatory;

    }
}
