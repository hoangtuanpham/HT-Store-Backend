package com.example.HTStore.service;

import com.example.HTStore.dto.CartRequest;
import com.example.HTStore.dto.CartResponse;

import java.util.List;

public interface CartService {

    CartResponse addToCart(CartRequest request);

    List<CartResponse> getCart(Long userId);

    CartResponse update(Long id, CartRequest request);

    void delete(Long id);

}
