package com.example.HTStore.service;

import com.example.HTStore.dto.ProductRequest;
import com.example.HTStore.dto.ProductResponse;
import com.example.HTStore.entity.Product;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    List<ProductResponse> getAll();

    ProductResponse getById(Long id);

    void delete(Long id);

}