
package com.resume_ecosystem_backend.repository;

import com.resume_ecosystem_backend.model.VerificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VerificationStatusRepository extends JpaRepository<VerificationStatus, Long> {
    List<VerificationStatus> findByModuleNameAndIsVerified(String moduleName, Boolean isVerified);
}
