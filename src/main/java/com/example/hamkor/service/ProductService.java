package com.example.hamkor.service;

import com.example.hamkor.dto.ProductDto;
import com.example.hamkor.model.Product;
import com.example.hamkor.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    public String create(ProductDto dto) {
        repository.save(dto);
        return "Product created";
    }

    public String update(Long id, ProductDto dto) {
        checkAffectedRows(repository.update(id, dto), "Product not found: " + id);
        return "Product updated";
    }

    public String delete(Long id) {
        checkAffectedRows(repository.delete(id), "Product not found: " + id);
        return "Product deleted";
    }

    private void checkAffectedRows(int affectedRows, String message) {
        if (affectedRows == 0) {
            throw new RuntimeException(message);
        }
    }
}
