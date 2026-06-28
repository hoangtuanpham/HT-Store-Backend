package com.example.HTStore.controller;


import com.example.HTStore.dto.CartRequest;
import com.example.HTStore.dto.CartResponse;
import com.example.HTStore.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartResponse> addToCart(
            @RequestBody CartRequest request) {

        return ResponseEntity.ok(cartService.addToCart(request));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartResponse>> getCart(
            @PathVariable Long userId) {

        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartResponse> update(
            @PathVariable Long id,
            @RequestBody CartRequest request) {

        return ResponseEntity.ok(cartService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        cartService.delete(id);

        return ResponseEntity.noContent().build();
    }
}