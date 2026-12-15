package com.varsha.placement_tracker;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    private final ApplicationRepository repository;

    public ApplicationService(ApplicationRepository repository) {
        this.repository = repository;
    }

    public List<ApplicationEntry> getApplications(String status) {
        if (status != null && !status.isBlank()) {
            return repository.findByStatusIgnoreCase(status.trim());
        }
        return repository.findAll();
    }

    public ApplicationEntry create(ApplicationEntry entry) {
        entry.setStatus(entry.getStatus().trim().toUpperCase());
        return repository.save(entry);
    }

    public Optional<ApplicationEntry> update(Long id, ApplicationEntry updated) {
        return repository.findById(id).map(existing -> {
            existing.setCompany(updated.getCompany().trim());
            existing.setRole(updated.getRole().trim());
            existing.setStatus(updated.getStatus().trim().toUpperCase());
            existing.setInterviewDate(updated.getInterviewDate());
            return repository.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
