package com.example.hamkor.repository;

import com.example.hamkor.dto.ProductDto;
import com.example.hamkor.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    int save(ProductDto dto);

    int update(Long id, ProductDto dto);

    int delete(Long id);
}
