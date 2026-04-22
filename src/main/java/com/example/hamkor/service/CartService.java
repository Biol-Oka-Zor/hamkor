package com.example.hamkor.service;

import com.example.hamkor.dto.CartDto;
import com.example.hamkor.model.Cart;
import com.example.hamkor.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository repository;

    public CartService(CartRepository repository) {
        this.repository = repository;
    }

    public List<Cart> getAll() {
        return repository.findAll();
    }

    public Cart getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart not found: " + id));
    }

    public String create(CartDto dto) {
        repository.save(dto);
        return "Cart created";
    }

    public String update(Long id, CartDto dto) {
        checkAffectedRows(repository.update(id, dto), "Cart not found: " + id);
        return "Cart updated";
    }

    public String delete(Long id) {
        checkAffectedRows(repository.delete(id), "Cart not found: " + id);
        return "Cart deleted";
    }

    private void checkAffectedRows(int affectedRows, String message) {
        if (affectedRows == 0) {
            throw new RuntimeException(message);
        }
    }
}
