package com.example.hamkor.repository;

import com.example.hamkor.dto.CartDto;
import com.example.hamkor.model.Cart;
import java.util.List;
import java.util.Optional;

public interface CartRepository {

    List<Cart> findAll();

    Optional<Cart> findById(Long id);

    int save(CartDto dto);

    int update(Long id, CartDto dto);

    int delete(Long id);
}
