package com.college.learningplatform.repository;

import com.college.learningplatform.entity.Performance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PerformanceRepository extends JpaRepository<Performance, Long> {
    List<Performance> findByUserId(Long userId);
    List<Performance> findByQuizId(Long quizId);
}
