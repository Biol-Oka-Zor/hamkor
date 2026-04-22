package com.example.hamkor.service;

import com.example.hamkor.dto.ChatDto;
import com.example.hamkor.model.Chat;
import com.example.hamkor.repository.ChatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final ChatRepository repository;

    public ChatService(ChatRepository repository) {
        this.repository = repository;
    }

    public List<Chat> getAll() {
        return repository.findAll();
    }

    public Chat getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chat not found: " + id));
    }

    public String create(ChatDto dto) {
        repository.save(dto);
        return "Chat created";
    }

    public String update(Long id, ChatDto dto) {
        checkAffectedRows(repository.update(id, dto), "Chat not found: " + id);
        return "Chat updated";
    }

    public String delete(Long id) {
        checkAffectedRows(repository.delete(id), "Chat not found: " + id);
        return "Chat deleted";
    }

    private void checkAffectedRows(int affectedRows, String message) {
        if (affectedRows == 0) {
            throw new RuntimeException(message);
        }
    }
}
