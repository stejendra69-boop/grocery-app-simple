package com.example.grocery.controller;

import com.example.grocery.entity.Product;
import com.example.grocery.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @PostMapping
    public Product create(@RequestBody Product product) { return service.save(product); }
}
