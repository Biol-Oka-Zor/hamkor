package com.example.hamkor.repository;

import com.example.hamkor.dto.UserSellerDto;
import com.example.hamkor.model.UserSeller;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserSellerRepositoryImpl implements UserSellerRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<UserSeller> rowMapper = (rs, rowNum) -> new UserSeller(
            rs.getLong("id"),
            rs.getString("user_name"),
            rs.getString("user_email"),
            rs.getString("user_tel"),
            rs.getString("user_company"),
            rs.getString("user_password")
    );

    public UserSellerRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<UserSeller> findAll() {
        return jdbcTemplate.query("select * from user_seller order by id", rowMapper);
    }

    @Override
    public Optional<UserSeller> findById(Long id) {
        List<UserSeller> result = jdbcTemplate.query("select * from user_seller where id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    @Override
    public int save(UserSellerDto dto) {
        return jdbcTemplate.update("""
                insert into user_seller (user_name, user_email, user_tel, user_company, user_password)
                values (?, ?, ?, ?, ?)
                """, dto.getUserName(), dto.getUserEmail(), dto.getUserTel(), dto.getUserCompany(), dto.getUserPassword());
    }

    @Override
    public int update(Long id, UserSellerDto dto) {
        return jdbcTemplate.update("""
                update user_seller
                set user_name = ?, user_email = ?, user_tel = ?, user_company = ?, user_password = ?
                where id = ?
                """, dto.getUserName(), dto.getUserEmail(), dto.getUserTel(), dto.getUserCompany(), dto.getUserPassword(), id);
    }

    @Override
    public int delete(Long id) {
        return jdbcTemplate.update("delete from user_seller where id = ?", id);
    }
}
