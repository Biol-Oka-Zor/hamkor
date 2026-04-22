package com.example.hamkor.repository;

import com.example.hamkor.dto.ChatDto;
import com.example.hamkor.model.Chat;
import java.util.List;
import java.util.Optional;

public interface ChatRepository {

    List<Chat> findAll();

    Optional<Chat> findById(Long id);

    int save(ChatDto dto);

    int update(Long id, ChatDto dto);

    int delete(Long id);
}
