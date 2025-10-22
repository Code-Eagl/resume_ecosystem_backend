
package com.resume_ecosystem_backend.repository;

import com.resume_ecosystem_backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
