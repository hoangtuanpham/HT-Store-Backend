package com.example.HTStore.service;

import com.example.HTStore.dto.CartRequest;
import com.example.HTStore.dto.CartResponse;
import com.example.HTStore.entity.Cart;
import com.example.HTStore.repository.CartRepository;
import com.example.HTStore.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Override
    public CartResponse addToCart(CartRequest request) {

        Cart cart = cartRepository
                .findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId())
                .orElse(null);

        if (cart == null) {

            cart = new Cart();

            cart.setUserId(request.getUserId());
            cart.setProductId(request.getProductId());
            cart.setQuantity(request.getQuantity());

        } else {

            cart.setQuantity(cart.getQuantity() + request.getQuantity());

        }

        cart = cartRepository.save(cart);

        return convert(cart);
    }

    @Override
    public List<CartResponse> getCart(Long userId) {

        return cartRepository.findByUserId(userId)
                .stream()
                .map(this::convert)
                .toList();
    }

    @Override
    public CartResponse update(Long id, CartRequest request) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.setQuantity(request.getQuantity());

        cart = cartRepository.save(cart);

        return convert(cart);
    }

    @Override
    public void delete(Long id) {

        cartRepository.deleteById(id);

    }

    private CartResponse convert(Cart cart) {

        return CartResponse.builder()
                .id(cart.getId())
                .userId(cart.getUserId())
                .productId(cart.getProductId())
                .quantity(cart.getQuantity())
                .build();
    }
}