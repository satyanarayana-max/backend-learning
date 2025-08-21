package com.college.learningplatform.repository;

import com.college.learningplatform.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import java.util.List;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByCourseId(Long courseId);
    List<Video> findByCourseIdIn(List<Long> courseIds);
    List<Video> findByStatus(String status);
}
