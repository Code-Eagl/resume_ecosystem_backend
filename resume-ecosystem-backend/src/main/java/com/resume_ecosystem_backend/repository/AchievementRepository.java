
package com.resume_ecosystem_backend.repository;

import  com.resume_ecosystem_backend.model.Achievement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AchievementRepository extends JpaRepository<Achievement, Long> {
}
