
package com.resume_ecosystem_backend.controller;

import com.resume_ecosystem_backend.model.VerificationStatus;
import com.resume_ecosystem_backend.repository.VerificationStatusRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/integration")
public class IntegrationController {
    private final VerificationStatusRepository verificationStatusRepository;

    public IntegrationController(VerificationStatusRepository verificationStatusRepository) {
        this.verificationStatusRepository = verificationStatusRepository;
    }

    /**
     * This endpoint acts as a mock webhook receiver from external platforms.
     * Expected payload example:
     * {
     *   "moduleName":"project",
     *   "moduleId":123,
     *   "isVerified":true
     * }
     */
    @PostMapping("/webhook")
    public ResponseEntity<?> webhook(@RequestBody Map<String, Object> payload){
        String moduleName = (String) payload.get("moduleName");
        Number moduleId = (Number) payload.get("moduleId");
        Boolean isVerified = (Boolean) payload.get("isVerified");
        if(moduleName==null || moduleId==null) return ResponseEntity.badRequest().body("invalid payload");

        VerificationStatus vs = new VerificationStatus();
        vs.setModuleName(moduleName);
        vs.setModuleId(moduleId.longValue());
        vs.setIsVerified(Boolean.TRUE.equals(isVerified));
        vs.setVerifiedOn(Instant.now());
        verificationStatusRepository.save(vs);

        // In a real system, you'd locate the corresponding record (project/course/etc.) and mark it verified.
        return ResponseEntity.ok(Map.of("status","received","verifyId", vs.getVerifyId()));
    }
}
