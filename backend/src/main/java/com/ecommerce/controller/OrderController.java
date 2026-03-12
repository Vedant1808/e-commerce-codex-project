package com.ecommerce.controller;

import com.ecommerce.dto.OrderStatusUpdateRequest;
import com.ecommerce.entity.Order;
import com.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @PostMapping
    public ResponseEntity<Order> create(Authentication authentication) { return ResponseEntity.ok(orderService.createOrder(authentication.getName())); }

    @GetMapping("/user")
    public ResponseEntity<List<Order>> userOrders(Authentication authentication) { return ResponseEntity.ok(orderService.getUserOrders(authentication.getName())); }

    @GetMapping("/admin")
    public ResponseEntity<List<Order>> allOrders() { return ResponseEntity.ok(orderService.getAllOrders()); }

    @PutMapping("/status")
    public ResponseEntity<Order> updateStatus(@Valid @RequestBody OrderStatusUpdateRequest request) { return ResponseEntity.ok(orderService.updateStatus(request)); }
}
