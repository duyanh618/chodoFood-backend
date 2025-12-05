package com.chodofood.controller;

import com.chodofood.dto.OrderDTO;
import com.chodofood.dto.OrderRequest; // Import từ package dto
import com.chodofood.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    
    private final OrderService orderService;
    
    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(
            @RequestBody OrderRequest request, // Dùng OrderRequest từ dto package
            @RequestHeader("User-Id") Long userId) {
        OrderDTO order = orderService.createOrder(request, userId);
        return ResponseEntity.ok(order);
    }
    
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getUserOrders(
            @RequestHeader("User-Id") Long userId) {
        List<OrderDTO> orders = orderService.getUserOrders(userId);
        return ResponseEntity.ok(orders);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(
            @PathVariable Long id,
            @RequestHeader("User-Id") Long userId) {
        OrderDTO order = orderService.getOrderById(id, userId);
        return ResponseEntity.ok(order);
    }
    
    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderDTO> cancelOrder(
            @PathVariable Long id,
            @RequestHeader("User-Id") Long userId) {
        OrderDTO order = orderService.cancelOrder(id, userId);
        return ResponseEntity.ok(order);
    }
}