package com.example.hamkor.controller;

import com.example.hamkor.dto.UserSellerDto;
import com.example.hamkor.model.UserSeller;
import com.example.hamkor.model.ApiResponse;
import com.example.hamkor.service.UserSellerService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user-sellers")
public class UserSellerController {

    private final UserSellerService service;

    public UserSellerController(UserSellerService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<UserSeller>> getAll() {
        return new ApiResponse<>(true, "UserSeller list", service.getAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<UserSeller> getById(@PathVariable Long id) {
        return new ApiResponse<>(true, "UserSeller found", service.getById(id));
    }

    @PostMapping
    public ApiResponse<String> create(@RequestBody UserSellerDto dto) {
        return new ApiResponse<>(true, service.create(dto), null);
    }

    @PutMapping("/{id}")
    public ApiResponse<String> update(@PathVariable Long id, @RequestBody UserSellerDto dto) {
        return new ApiResponse<>(true, service.update(id, dto), null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        return new ApiResponse<>(true, service.delete(id), null);
    }
}
