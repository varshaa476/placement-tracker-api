package com.varsha.placement_tracker;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    @GetMapping
    public List<ApplicationEntry> getAll(@RequestParam(required = false) String status) {
        return service.getApplications(status);
    }

    @PostMapping
    public ResponseEntity<ApplicationEntry> create(@Valid @RequestBody ApplicationEntry entry) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(entry));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationEntry> update(@PathVariable Long id,
                                                   @Valid @RequestBody ApplicationEntry updated) {
        return service.update(id, updated)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!service.delete(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
