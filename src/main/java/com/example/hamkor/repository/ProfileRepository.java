package com.example.hamkor.repository;

import com.example.hamkor.dto.ProfileDto;
import com.example.hamkor.model.Profile;
import java.util.List;
import java.util.Optional;

public interface ProfileRepository {

    List<Profile> findAll();

    Optional<Profile> findById(Long id);

    int save(ProfileDto dto);

    int update(Long id, ProfileDto dto);

    int delete(Long id);
}
