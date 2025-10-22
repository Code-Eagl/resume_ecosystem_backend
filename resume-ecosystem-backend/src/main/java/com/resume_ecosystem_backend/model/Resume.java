
package com.resume_ecosystem_backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;


@Entity
@Table(name = "resumes")
@Getter @Setter @NoArgsConstructor
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long resumeId;

    private String resumeTitle;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private Instant lastUpdated;
}
