package com.example.grocery.service;

import com.example.grocery.entity.Product;
import com.example.grocery.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAll() { return repo.findAll(); }
    public Optional<Product> getById(Long id) { return repo.findById(id); }
    public List<Product> getByCategory(String category) { return repo.findByCategory(category); }
    public Product save(Product p) { return repo.save(p); }
}
