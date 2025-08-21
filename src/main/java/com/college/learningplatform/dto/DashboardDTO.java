package com.college.learningplatform.dto;

import java.util.List;

public class DashboardDTO {
    private Long userId;
    private List<CourseDTO> enrolledCourses;
    private int totalQuizzes;
    private int totalVideos;
    private int totalScore;

    // Getters and setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public List<CourseDTO> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(List<CourseDTO> enrolledCourses) { this.enrolledCourses = enrolledCourses; }
    public int getTotalQuizzes() { return totalQuizzes; }
    public void setTotalQuizzes(int totalQuizzes) { this.totalQuizzes = totalQuizzes; }
    public int getTotalVideos() { return totalVideos; }
    public void setTotalVideos(int totalVideos) { this.totalVideos = totalVideos; }
    public int getTotalScore() { return totalScore; }
    public void setTotalScore(int totalScore) { this.totalScore = totalScore; }
}
