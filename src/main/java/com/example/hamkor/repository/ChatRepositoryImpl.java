package com.example.hamkor.repository;

import com.example.hamkor.dto.ChatDto;
import com.example.hamkor.model.Chat;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ChatRepositoryImpl implements ChatRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Chat> rowMapper = (rs, rowNum) -> new Chat(
            rs.getLong("id"),
            rs.getString("chat_sender"),
            rs.getString("chat_receiver"),
            rs.getString("chat_message"),
            rs.getTimestamp("chat_time").toLocalDateTime()
    );

    public ChatRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Chat> findAll() {
        return jdbcTemplate.query("select * from chat order by id", rowMapper);
    }

    @Override
    public Optional<Chat> findById(Long id) {
        List<Chat> result = jdbcTemplate.query("select * from chat where id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    @Override
    public int save(ChatDto dto) {
        return jdbcTemplate.update("""
                insert into chat (chat_sender, chat_receiver, chat_message, chat_time)
                values (?, ?, ?, ?)
                """, dto.getChatSender(), dto.getChatReceiver(), dto.getChatMessage(), dto.getChatTime());
    }

    @Override
    public int update(Long id, ChatDto dto) {
        return jdbcTemplate.update("""
                update chat
                set chat_sender = ?, chat_receiver = ?, chat_message = ?, chat_time = ?
                where id = ?
                """, dto.getChatSender(), dto.getChatReceiver(), dto.getChatMessage(), dto.getChatTime(), id);
    }

    @Override
    public int delete(Long id) {
        return jdbcTemplate.update("delete from chat where id = ?", id);
    }
}
