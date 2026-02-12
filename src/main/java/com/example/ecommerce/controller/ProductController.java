package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;


@RequestMapping
@RestController
public class ProductController {

    @Autowired
    private ProductService productService;


    @PostMapping("/product")
    public ResponseEntity save(@RequestBody ProductDTO productDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(productDTO));
    }

    @GetMapping("/product")
    public ResponseEntity getAll(@RequestParam(required = false, defaultValue = "0") int page,
                                 @RequestParam(required = false, defaultValue = "5") int items){

        return ResponseEntity.accepted().body(productService.getAll(page, items));
//        ResponseEntity.status(HttpStatus.ACCEPTED).body();
    }

    @DeleteMapping("/product/{id}")
    public void delete(@PathVariable UUID id){

        productService.delete(id);
    }


    @PutMapping("/product/{id}")
    public ResponseEntity update(@PathVariable UUID id,
                                 @RequestBody ProductDTO productDTO){

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(productService.update(id, productDTO));
    }

    @GetMapping("/product/{id}/status")
    public ResponseEntity orderStatus(@PathVariable(required = false) UUID id){

        return null;
    }

    @GetMapping("/product/{id}")
    public Optional<Product> findById(@PathVariable(required = true) UUID id){

       return productService.findById(id);
    }

    @GetMapping("/product/low-stock/{limit}")
    public ResponseEntity getLowStock(@PathVariable Integer limit){

        return ResponseEntity.status(HttpStatus.OK).body(productService.lowStock(limit));
    }
}
