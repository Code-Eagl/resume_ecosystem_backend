
package com.resume_ecosystem_backend.repository;

import com.resume_ecosystem_backend.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByVerified(Boolean verified);
}
