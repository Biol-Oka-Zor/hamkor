package com.example.hamkor.repository;

import com.example.hamkor.dto.ComentDto;
import com.example.hamkor.model.Coment;
import java.util.List;
import java.util.Optional;

public interface ComentRepository {

    List<Coment> findAll();

    Optional<Coment> findById(Long id);

    int save(ComentDto dto);

    int update(Long id, ComentDto dto);

    int delete(Long id);
}
