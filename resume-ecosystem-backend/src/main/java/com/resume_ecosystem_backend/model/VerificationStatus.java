
package com.resume_ecosystem_backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "verification_status")
@Getter @Setter @NoArgsConstructor
public class VerificationStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long verifyId;

    private String moduleName; // e.g., 'project', 'course'
    private Long moduleId;
    private Boolean isVerified = false;
    private Instant verifiedOn;
}
