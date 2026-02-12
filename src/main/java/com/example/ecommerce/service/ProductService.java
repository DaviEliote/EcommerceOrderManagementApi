package com.example.ecommerce.service;


import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Orders;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.exceptions.InsufficientStockException;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;


    public Page<Product> getAll(int page, int itens) {

        Pageable pageable = PageRequest.of(page, itens);

       return productRepository.findAll(pageable);


    }

    public Product save(ProductDTO productDTO) {

        Product product = new Product();

        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        if (productDTO.getStock() >= 0) {
            product.setStock(productDTO.getStock());
            return productRepository.save(product);
        } else {
            throw new RuntimeException("You can't set the stock lower than 0 ");

        }


    }

    public void delete(UUID id) {

        productRepository.deleteById(id);
    }

    public Product update(UUID id, ProductDTO productDTO) {


        Product product = (Product) productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found" + productDTO.getId()));

        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        if (productDTO.getStock() >= 0) {
            product.setStock(productDTO.getStock());
            return productRepository.save(product);
        } else {
            throw new RuntimeException("You can't set the stock lower than 0 ");

        }

    }

    public Enum orderStatus(UUID id) {

        Orders order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));

        return null;
    }

    public Optional<List<Product>> lowStock(Integer limit) {

        List<Product> product = productRepository.findAll();
        final List<Product> pro = new ArrayList<>();
        try{
        for (Product p : product){

            if(p.getStock() <= limit){

                pro.add(p);


            }
        }} catch (InsufficientStockException e){
            throw new InsufficientStockException(e.getMessage());
        }
        System.out.println(pro);
        return Optional.of(pro);

    }


    public Optional<Product> findById(UUID id){

        return productRepository.findById(id);
    }
}
