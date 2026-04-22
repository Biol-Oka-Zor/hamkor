package com.example.hamkor.service;

import com.example.hamkor.dto.ComentDto;
import com.example.hamkor.model.Coment;
import com.example.hamkor.repository.ComentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComentService {

    private final ComentRepository repository;

    public ComentService(ComentRepository repository) {
        this.repository = repository;
    }

    public List<Coment> getAll() {
        return repository.findAll();
    }

    public Coment getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coment not found: " + id));
    }

    public String create(ComentDto dto) {
        repository.save(dto);
        return "Coment created";
    }

    public String update(Long id, ComentDto dto) {
        checkAffectedRows(repository.update(id, dto), "Coment not found: " + id);
        return "Coment updated";
    }

    public String delete(Long id) {
        checkAffectedRows(repository.delete(id), "Coment not found: " + id);
        return "Coment deleted";
    }

    private void checkAffectedRows(int affectedRows, String message) {
        if (affectedRows == 0) {
            throw new RuntimeException(message);
        }
    }
}
