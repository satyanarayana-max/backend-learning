package com.college.learningplatform.repository;

import com.college.learningplatform.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import java.util.List;

import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCourseId(Long courseId);
    List<Quiz> findByCourseIdIn(List<Long> courseIds);
    List<Quiz> findByStatus(String status);
}
