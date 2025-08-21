package com.college.learningplatform.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.learningplatform.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
	List<Course> findByStatus(String status);
}
