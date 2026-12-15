package com.varsha.placement_tracker;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<ApplicationEntry, Long> {
    List<ApplicationEntry> findByStatusIgnoreCase(String status);
}
