package com.example.hamkor.service;
import com.example.hamkor.dto.ProfileDto;
import com.example.hamkor.model.Profile;
import com.example.hamkor.repository.ProfileRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfileService {

    private final ProfileRepository repository;

    public ProfileService(ProfileRepository repository) {
        this.repository = repository;
    }

    public List<Profile> getAll() {
        return repository.findAll();
    }

    public Profile getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile not found: " + id));
    }

    public String create(ProfileDto dto) {
        repository.save(dto);
        return "Profile created";
    }

    public String update(Long id, ProfileDto dto) {
        checkAffectedRows(repository.update(id, dto), "Profile not found: " + id);
        return "Profile updated";
    }

    public String delete(Long id) {
        checkAffectedRows(repository.delete(id), "Profile not found: " + id);
        return "Profile deleted";
    }

    private void checkAffectedRows(int affectedRows, String message) {
        if (affectedRows == 0) {
            throw new RuntimeException(message);
        }
    }
}
