package com.college.learningplatform.service;

import com.college.learningplatform.dto.DashboardDTO;
import com.college.learningplatform.dto.CourseDTO;
import com.college.learningplatform.entity.StudentDashboard;
import com.college.learningplatform.entity.User;
import com.college.learningplatform.repository.StudentDashboardRepository;
import com.college.learningplatform.repository.PerformanceRepository;
import com.college.learningplatform.repository.VideoRepository;
import com.college.learningplatform.repository.QuizRepository;
import com.college.learningplatform.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    @Autowired
    private StudentDashboardRepository dashboardRepository;
    @Autowired
    private PerformanceRepository performanceRepository;
    @Autowired
    private VideoRepository videoRepository;
    @Autowired
    private QuizRepository quizRepository;
    @Autowired
    private CourseRepository courseRepository;

    public DashboardDTO getDashboard(Long userId) {
        Optional<StudentDashboard> dashOpt = dashboardRepository.findByUserId(userId);
        if (dashOpt.isEmpty()) return null;
        StudentDashboard dash = dashOpt.get();
        DashboardDTO dto = new DashboardDTO();
        dto.setUserId(userId);
        dto.setEnrolledCourses(dash.getEnrolledCourses().stream().map(c -> {
            CourseDTO cdto = new CourseDTO();
            cdto.setId(c.getId());
            cdto.setTitle(c.getTitle());
            cdto.setDescription(c.getDescription());
            return cdto;
        }).collect(Collectors.toList()));
        dto.setTotalQuizzes((int) quizRepository.findByCourseIdIn(
            dash.getEnrolledCourses().stream().map(c -> c.getId()).collect(Collectors.toList())
        ).size());
        dto.setTotalVideos((int) videoRepository.findByCourseIdIn(
            dash.getEnrolledCourses().stream().map(c -> c.getId()).collect(Collectors.toList())
        ).size());
        dto.setTotalScore(performanceRepository.findByUserId(userId).stream().mapToInt(p -> p.getScore()).sum());
        return dto;
    }
}
