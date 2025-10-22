
package com.resume_ecosystem_backend.controller;

import com.resume_ecosystem_backend.model.Resume;
import com.resume_ecosystem_backend.model.User;
import com.resume_ecosystem_backend.service.ResumeService;
import com.resume_ecosystem_backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {
    private final ResumeService resumeService;
    private final UserService userService;

    public ResumeController(ResumeService resumeService, UserService userService) {
        this.resumeService = resumeService;
        this.userService = userService;
    }

    @PostMapping("/create/{userId}")
    public ResponseEntity<?> create(@PathVariable Long userId, @RequestBody Resume r){
        User u = userService.getUserById(userId);
        if(u==null) return ResponseEntity.badRequest().body("Invalid user");
        r.setUser(u);
        r.setLastUpdated(Instant.now());
        Resume out = resumeService.createResume(r);
        return ResponseEntity.ok(out);
    }

    @GetMapping("/user/{userId}")
    public List<Resume> getByUser(@PathVariable Long userId){ return resumeService.getByUserId(userId); }
}
