package com.example.HTStore.controller;

import com.example.HTStore.dto.OrderRequest;
import com.example.HTStore.dto.OrderResponse;
import com.example.HTStore.service.OrderService;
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
    public ResponseEntity<OrderResponse> createOrder(
            @RequestBody OrderRequest request) {

        return ResponseEntity.ok(orderService.createOrder(request));

    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<OrderResponse>> getOrders(
            @PathVariable Long userId) {

        return ResponseEntity.ok(orderService.getOrders(userId));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        orderService.delete(id);

        return ResponseEntity.noContent().build();

    }

}
