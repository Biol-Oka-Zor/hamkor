package com.example.hamkor.repository;

import com.example.hamkor.dto.ProfileDto;
import com.example.hamkor.model.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProfileRepositoryImpl implements ProfileRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Profile> rowMapper = (rs, rowNum) -> new Profile(
            rs.getLong("id"),
            rs.getString("profile_name"),
            rs.getString("profile_email"),
            rs.getString("profile_tel"),
            rs.getString("profile_city"),
            rs.getString("profile_about")
    );

    public ProfileRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Profile> findAll() {
        return jdbcTemplate.query("select * from profile order by id", rowMapper);
    }

    @Override
    public Optional<Profile> findById(Long id) {
        List<Profile> result = jdbcTemplate.query("select * from profile where id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    @Override
    public int save(ProfileDto dto) {
        return jdbcTemplate.update("""
                insert into profile (profile_name, profile_email, profile_tel, profile_city, profile_about)
                values (?, ?, ?, ?, ?)
                """, dto.getProfileName(), dto.getProfileEmail(), dto.getProfileTel(), dto.getProfileCity(), dto.getProfileAbout());
    }

    @Override
    public int update(Long id, ProfileDto dto) {
        return jdbcTemplate.update("""
                update profile
                set profile_name = ?, profile_email = ?, profile_tel = ?, profile_city = ?, profile_about = ?
                where id = ?
                """, dto.getProfileName(), dto.getProfileEmail(), dto.getProfileTel(), dto.getProfileCity(), dto.getProfileAbout(), id);
    }

    @Override
    public int delete(Long id) {
        return jdbcTemplate.update("delete from profile where id = ?", id);
    }
}
