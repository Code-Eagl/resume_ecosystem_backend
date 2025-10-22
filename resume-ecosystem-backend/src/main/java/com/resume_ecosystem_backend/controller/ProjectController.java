
package com.resume_ecosystem_backend.controller;

import com.resume_ecosystem_backend.model.Project;
import com.resume_ecosystem_backend.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public Project create(@RequestBody Project p){ return projectService.save(p); }

    @GetMapping
    public List<Project> getAll(){ return projectService.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        Project p = projectService.getById(id);
        if(p==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(p);
    }
}
