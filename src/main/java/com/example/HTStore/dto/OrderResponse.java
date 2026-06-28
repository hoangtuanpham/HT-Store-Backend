package com.example.HTStore.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class OrderResponse {

    private Long id;

    private Long userId;

    private Double totalPrice;

    private String status;

}