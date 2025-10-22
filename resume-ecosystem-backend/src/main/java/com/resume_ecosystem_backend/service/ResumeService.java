
package com.resume_ecosystem_backend.service;

import com.resume_ecosystem_backend.model.Resume;
import com.resume_ecosystem_backend.repository.ResumeRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ResumeService {
    private final ResumeRepository resumeRepository;

    public ResumeService(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    public Resume createResume(Resume r){
        r.setLastUpdated(Instant.now());
        return resumeRepository.save(r);
    }

    public List<Resume> getByUserId(Long userId){ return resumeRepository.findByUserUserId(userId); }
}
