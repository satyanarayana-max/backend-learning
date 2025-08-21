package com.college.learningplatform.repository;

import com.college.learningplatform.entity.StudentDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentDashboardRepository extends JpaRepository<StudentDashboard, Long> {
    Optional<StudentDashboard> findByUserId(Long userId);
}
