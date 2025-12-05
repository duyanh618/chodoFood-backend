package com.chodofood.controller;

import com.chodofood.dto.*;
import com.chodofood.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    
    private final CartService cartService;
    
    @GetMapping
    public ResponseEntity<List<CartItemDTO>> getCart(
            @RequestHeader("User-Id") Long userId) {
        List<CartItemDTO> cartItems = cartService.getCart(userId);
        return ResponseEntity.ok(cartItems);
    }
    
    @PostMapping("/items")
    public ResponseEntity<List<CartItemDTO>> addToCart(
            @RequestHeader("User-Id") Long userId,
            @RequestBody AddToCartRequest request) {
        List<CartItemDTO> cartItems = cartService.addToCart(
            userId, request.getProductId(), request.getQuantity());
        return ResponseEntity.ok(cartItems);
    }
    
    @PutMapping("/items/{id}")
    public ResponseEntity<List<CartItemDTO>> updateCartItem(
            @RequestHeader("User-Id") Long userId,
            @PathVariable Long id,
            @RequestBody UpdateCartRequest request) {
        List<CartItemDTO> cartItems = cartService.updateCartItem(
            userId, id, request.getQuantity());
        return ResponseEntity.ok(cartItems);
    }
    
    @DeleteMapping("/items/{id}")
    public ResponseEntity<List<CartItemDTO>> removeFromCart(
            @RequestHeader("User-Id") Long userId,
            @PathVariable Long id) {
        List<CartItemDTO> cartItems = cartService.removeFromCart(userId, id);
        return ResponseEntity.ok(cartItems);
    }
    
    @DeleteMapping
    public ResponseEntity<Void> clearCart(
            @RequestHeader("User-Id") Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/count")
    public ResponseEntity<Integer> getCartCount(
            @RequestHeader("User-Id") Long userId) {
        Integer count = cartService.getCartCount(userId);
        return ResponseEntity.ok(count);
    }
}