package com.example.hamkor.repository;

import com.example.hamkor.dto.UserBuyerDto;
import com.example.hamkor.model.UserBuyer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserBuyerRepositoryImpl implements UserBuyerRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<UserBuyer> rowMapper = (rs, rowNum) -> new UserBuyer(
            rs.getLong("id"),
            rs.getString("user_name"),
            rs.getString("user_email"),
            rs.getString("user_tel"),
            rs.getString("user_city"),
            rs.getString("user_work")
    );

    public UserBuyerRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<UserBuyer> findAll() {
        return jdbcTemplate.query("select * from user_buyer order by id", rowMapper);
    }

    @Override
    public Optional<UserBuyer> findById(Long id) {
        List<UserBuyer> result = jdbcTemplate.query("select * from user_buyer where id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    @Override
    public int save(UserBuyerDto dto) {
        return jdbcTemplate.update("""
                insert into user_buyer (user_name, user_email, user_tel, user_city, user_work)
                values (?, ?, ?, ?, ?)
                """, dto.getUserName(), dto.getUserEmail(), dto.getUserTel(), dto.getUserCity(), dto.getUserWork());
    }

    @Override
    public int update(Long id, UserBuyerDto dto) {
        return jdbcTemplate.update("""
                update user_buyer
                set user_name = ?, user_email = ?, user_tel = ?, user_city = ?, user_work = ?
                where id = ?
                """, dto.getUserName(), dto.getUserEmail(), dto.getUserTel(), dto.getUserCity(), dto.getUserWork(), id);
    }

    @Override
    public int delete(Long id) {
        return jdbcTemplate.update("delete from user_buyer where id = ?", id);
    }
}
