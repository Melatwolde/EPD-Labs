package com.ctbe.melatwoldegiorgis.controller;

import com.ctbe.melatwoldegiorgis.model.Product;
import com.ctbe.melatwoldegiorgis.service.melatwoldegiorgis;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final melatwoldegiorgis melatwoldegiorgis;
    public ProductController(melatwoldegiorgis melatwoldegiorgis) {
        this.melatwoldegiorgis = melatwoldegiorgis;
    }
    // ── GET /products ────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(melatwoldegiorgis.findAll());
    }
    // ── GET /products/{id} ───────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return melatwoldegiorgis.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    // ── POST /products ───────────────────────────────────────
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product saved = melatwoldegiorgis.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
