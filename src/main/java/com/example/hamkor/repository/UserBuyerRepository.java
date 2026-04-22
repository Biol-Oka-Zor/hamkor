package com.example.hamkor.repository;

import com.example.hamkor.dto.UserBuyerDto;
import com.example.hamkor.model.UserBuyer;
import java.util.List;
import java.util.Optional;

public interface UserBuyerRepository {

    List<UserBuyer> findAll();

    Optional<UserBuyer> findById(Long id);

    int save(UserBuyerDto dto);

    int update(Long id, UserBuyerDto dto);

    int delete(Long id);
}
