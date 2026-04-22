package com.example.hamkor.service;

import com.example.hamkor.dto.UserSellerDto;
import com.example.hamkor.model.UserSeller;
import com.example.hamkor.repository.UserSellerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserSellerService {

    private final UserSellerRepository repository;

    public UserSellerService(UserSellerRepository repository) {
        this.repository = repository;
    }

    public List<UserSeller> getAll() {
        return repository.findAll();
    }

    public UserSeller getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("UserSeller not found: " + id));
    }

    public String create(UserSellerDto dto) {
        repository.save(dto);
        return "UserSeller created";
    }

    public String update(Long id, UserSellerDto dto) {
        checkAffectedRows(repository.update(id, dto), "UserSeller not found: " + id);
        return "UserSeller updated";
    }

    public String delete(Long id) {
        checkAffectedRows(repository.delete(id), "UserSeller not found: " + id);
        return "UserSeller deleted";
    }

    private void checkAffectedRows(int affectedRows, String message) {
        if (affectedRows == 0) {
            throw new RuntimeException(message);
        }
    }
}
