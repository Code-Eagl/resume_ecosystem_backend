
package com.resume_ecosystem_backend.service;

import com.resume_ecosystem_backend.model.Project;
import com.resume_ecosystem_backend.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public Project save(Project p){ return projectRepository.save(p); }
    public List<Project> getAll(){ return projectRepository.findAll(); }
    public Project getById(Long id){ return projectRepository.findById(id).orElse(null); }
}
