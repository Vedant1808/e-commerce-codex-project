package com.ecommerce.controller;

import com.ecommerce.dto.CartRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    @GetMapping
    public ResponseEntity<Map<String, String>> getCart() { return ResponseEntity.ok(Map.of("message", "Cart endpoint ready")); }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> add(@Valid @RequestBody CartRequest request) {
        return ResponseEntity.ok(Map.of("message", "Product added", "productId", request.getProductId(), "quantity", request.getQuantity()));
    }

    @PutMapping("/update")
    public ResponseEntity<Map<String, String>> update(@Valid @RequestBody CartRequest request) { return ResponseEntity.ok(Map.of("message", "Cart updated")); }

    @DeleteMapping("/remove")
    public ResponseEntity<Map<String, String>> remove(@RequestParam Long productId) { return ResponseEntity.ok(Map.of("message", "Product removed", "productId", String.valueOf(productId))); }
}
