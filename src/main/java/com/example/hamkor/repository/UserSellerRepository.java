package com.example.hamkor.repository;

import com.example.hamkor.dto.UserSellerDto;
import com.example.hamkor.model.UserSeller;
import java.util.List;
import java.util.Optional;

public interface UserSellerRepository {

    List<UserSeller> findAll();

    Optional<UserSeller> findById(Long id);

    int save(UserSellerDto dto);

    int update(Long id, UserSellerDto dto);

    int delete(Long id);
}
