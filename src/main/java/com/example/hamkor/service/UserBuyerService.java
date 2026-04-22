package com.example.hamkor.service;

import com.example.hamkor.dto.UserBuyerDto;
import com.example.hamkor.model.UserBuyer;
import com.example.hamkor.repository.UserBuyerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserBuyerService {

    private final UserBuyerRepository repository;

    public UserBuyerService(UserBuyerRepository repository) {
        this.repository = repository;
    }

    public List<UserBuyer> getAll() {
        return repository.findAll();
    }

    public UserBuyer getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("UserBuyer not found: " + id));
    }

    public String create(UserBuyerDto dto) {
        repository.save(dto);
        return "UserBuyer created";
    }

    public String update(Long id, UserBuyerDto dto) {
        checkAffectedRows(repository.update(id, dto), "UserBuyer not found: " + id);
        return "UserBuyer updated";
    }

    public String delete(Long id) {
        checkAffectedRows(repository.delete(id), "UserBuyer not found: " + id);
        return "UserBuyer deleted";
    }

    private void checkAffectedRows(int affectedRows, String message) {
        if (affectedRows == 0) {
            throw new RuntimeException(message);
        }
    }
}
