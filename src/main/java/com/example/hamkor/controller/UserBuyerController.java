package com.example.hamkor.controller;

import com.example.hamkor.dto.UserBuyerDto;
import com.example.hamkor.model.UserBuyer;
import com.example.hamkor.model.ApiResponse;
import com.example.hamkor.service.UserBuyerService;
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
@RequestMapping("/api/user-buyers")
public class UserBuyerController {

    private final UserBuyerService service;

    public UserBuyerController(UserBuyerService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<UserBuyer>> getAll() {
        return new ApiResponse<>(true, "UserBuyer list", service.getAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<UserBuyer> getById(@PathVariable Long id) {
        return new ApiResponse<>(true, "UserBuyer found", service.getById(id));
    }

    @PostMapping
    public ApiResponse<String> create(@RequestBody UserBuyerDto dto) {
        return new ApiResponse<>(true, service.create(dto), null);
    }

    @PutMapping("/{id}")
    public ApiResponse<String> update(@PathVariable Long id, @RequestBody UserBuyerDto dto) {
        return new ApiResponse<>(true, service.update(id, dto), null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        return new ApiResponse<>(true, service.delete(id), null);
    }
}
