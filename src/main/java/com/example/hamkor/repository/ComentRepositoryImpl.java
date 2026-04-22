package com.example.hamkor.repository;

import com.example.hamkor.dto.ComentDto;
import com.example.hamkor.model.Coment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ComentRepositoryImpl implements ComentRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Coment> rowMapper = (rs, rowNum) -> new Coment(
            rs.getLong("id"),
            rs.getString("coment_author"),
            rs.getString("coment_text"),
            rs.getTimestamp("coment_time").toLocalDateTime()
    );

    public ComentRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Coment> findAll() {
        return jdbcTemplate.query("select * from coment order by id", rowMapper);
    }

    @Override
    public Optional<Coment> findById(Long id) {
        List<Coment> result = jdbcTemplate.query("select * from coment where id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    @Override
    public int save(ComentDto dto) {
        return jdbcTemplate.update("""
                insert into coment (coment_author, coment_text, coment_time)
                values (?, ?, ?)
                """, dto.getComentAuthor(), dto.getComentText(), dto.getComentTime());
    }

    @Override
    public int update(Long id, ComentDto dto) {
        return jdbcTemplate.update("""
                update coment
                set coment_author = ?, coment_text = ?, coment_time = ?
                where id = ?
                """, dto.getComentAuthor(), dto.getComentText(), dto.getComentTime(), id);
    }

    @Override
    public int delete(Long id) {
        return jdbcTemplate.update("delete from coment where id = ?", id);
    }
}
