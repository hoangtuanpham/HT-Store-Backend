package com.example.HTStore.service;

import com.example.HTStore.dto.OrderRequest;
import com.example.HTStore.dto.OrderResponse;
import com.example.HTStore.entity.Cart;
import com.example.HTStore.entity.Order;
import com.example.HTStore.entity.OrderDetail;
import com.example.HTStore.entity.Product;
import com.example.HTStore.repository.CartRepository;
import com.example.HTStore.repository.OrderDetailRepository;
import com.example.HTStore.repository.OrderRepository;
import com.example.HTStore.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    private final OrderDetailRepository orderDetailRepository;

    private final CartRepository cartRepository;

    private final ProductRepository productRepository;

    @Override
    public OrderResponse createOrder(OrderRequest request) {
        List<Cart> carts = cartRepository.findByUserId(request.getUserId());

        if (carts.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }
        double totalPrice = 0;

        for (Cart cart : carts) {

            Product product = productRepository.findById(cart.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            totalPrice += product.getPrice() * cart.getQuantity();
        }
        Order order = new Order();

        order.setUserId(request.getUserId());

        order.setTotalPrice(totalPrice);

        order.setStatus("PENDING");

        order = orderRepository.save(order);

        for (Cart cart : carts) {
            Product product = productRepository.findById(cart.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderDetail orderDetail = new OrderDetail();

            orderDetail.setOrderId(order.getId());
            orderDetail.setProductId(cart.getProductId());
            orderDetail.setQuantity(cart.getQuantity());
            orderDetail.setPrice(product.getPrice());

            orderDetailRepository.save(orderDetail);

        }

        cartRepository.deleteAll(carts);

        return convert(order);
    }

    @Override
    public List<OrderResponse> getOrders(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::convert)
                .toList();
    }

    @Override
    public void delete(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        orderRepository.delete(order);

    }

    private OrderResponse convert(Order order) {

        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .build();

    }
}
