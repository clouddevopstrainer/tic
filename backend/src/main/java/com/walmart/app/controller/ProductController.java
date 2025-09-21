package com.walmart.app.controller;

import com.walmart.app.model.Product;
import com.walmart.app.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repo;
    public ProductController(ProductRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Product> getAll() { return repo.findAll(); }

    @PostMapping
    public Product addProduct(@RequestBody Product product) { return repo.save(product); }
}