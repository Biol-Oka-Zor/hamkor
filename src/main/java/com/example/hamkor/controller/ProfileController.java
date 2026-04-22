package com.example.hamkor.controller;

import com.example.hamkor.dto.ProfileDto;
import com.example.hamkor.model.ApiResponse;
import com.example.hamkor.model.Profile;
import com.example.hamkor.service.ProfileService;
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
@RequestMapping("/api/profiles")
public class ProfileController {

    private final ProfileService service;

    public ProfileController(ProfileService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<Profile>> getAll() {
        return new ApiResponse<>(true, "Profile list", service.getAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Profile> getById(@PathVariable Long id) {
        return new ApiResponse<>(true, "Profile found", service.getById(id));
    }

    @PostMapping
    public ApiResponse<String> create(@RequestBody ProfileDto dto) {
        return new ApiResponse<>(true, service.create(dto), null);
    }

    @PutMapping("/{id}")
    public ApiResponse<String> update(@PathVariable Long id, @RequestBody ProfileDto dto) {
        return new ApiResponse<>(true, service.update(id, dto), null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        return new ApiResponse<>(true, service.delete(id), null);
    }
}
