package com.college.learningplatform.repository;

import com.college.learningplatform.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByUserId(Long userId);
    List<Enrollment> findByCourseId(Long courseId);
    void deleteByUserIdAndCourseId(Long userId, Long courseId);
}
