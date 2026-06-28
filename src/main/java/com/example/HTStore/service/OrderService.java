package com.example.HTStore.service;

import com.example.HTStore.dto.OrderRequest;
import com.example.HTStore.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request);

    List<OrderResponse> getOrders(Long userId);

    void delete(Long id);

}
