package com.example.hamkor.controller;

import com.example.hamkor.dto.ChatDto;
import com.example.hamkor.model.Chat;
import com.example.hamkor.model.ApiResponse;
import com.example.hamkor.service.ChatService;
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
@RequestMapping("/api/chats")
public class ChatController {

    private final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<Chat>> getAll() {
        return new ApiResponse<>(true, "Chat list", service.getAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Chat> getById(@PathVariable Long id) {
        return new ApiResponse<>(true, "Chat found", service.getById(id));
    }

    @PostMapping
    public ApiResponse<String> create(@RequestBody ChatDto dto) {
        return new ApiResponse<>(true, service.create(dto), null);
    }

    @PutMapping("/{id}")
    public ApiResponse<String> update(@PathVariable Long id, @RequestBody ChatDto dto) {
        return new ApiResponse<>(true, service.update(id, dto), null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        return new ApiResponse<>(true, service.delete(id), null);
    }
}
