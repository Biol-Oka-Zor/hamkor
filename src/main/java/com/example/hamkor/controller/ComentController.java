package com.example.hamkor.controller;

import com.example.hamkor.dto.ComentDto;
import com.example.hamkor.model.ApiResponse;
import com.example.hamkor.model.Coment;
import com.example.hamkor.service.ComentService;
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
@RequestMapping("/api/coments")
public class ComentController {

    private final ComentService service;

    public ComentController(ComentService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<Coment>> getAll() {
        return new ApiResponse<>(true, "Coment list", service.getAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Coment> getById(@PathVariable Long id) {
        return new ApiResponse<>(true, "Coment found", service.getById(id));
    }

    @PostMapping
    public ApiResponse<String> create(@RequestBody ComentDto dto) {
        return new ApiResponse<>(true, service.create(dto), null);
    }

    @PutMapping("/{id}")
    public ApiResponse<String> update(@PathVariable Long id, @RequestBody ComentDto dto) {
        return new ApiResponse<>(true, service.update(id, dto), null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        return new ApiResponse<>(true, service.delete(id), null);
    }
}
