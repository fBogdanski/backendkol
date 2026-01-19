package org.example.kol.controller;

import org.example.kol.dto.ProductRequestDTO;
import org.example.kol.dto.ProductResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.example.kol.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> addProduct(@Valid @RequestBody ProductRequestDTO request) {
        return ResponseEntity.ok(productService.createProduct(request));
        // Implementation for adding a product
    }

    @GetMapping
    public List<ProductResponseDTO> getAll() {
        // Implementation for retrieving a product
        return productService.getAllProducts();
    }
}
