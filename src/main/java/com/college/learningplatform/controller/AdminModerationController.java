package com.college.learningplatform.controller;

import com.college.learningplatform.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/moderation")
public class AdminModerationController {
    @Autowired
    private AdminService adminService;

    @PutMapping("/course/{courseId}/status")
    public ResponseEntity<Void> updateCourseStatus(@PathVariable Long courseId, @RequestParam String status) {
        adminService.updateCourseStatus(courseId, status);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/video/{videoId}/status")
    public ResponseEntity<Void> updateVideoStatus(@PathVariable Long videoId, @RequestParam String status) {
        adminService.updateVideoStatus(videoId, status);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/quiz/{quizId}/status")
    public ResponseEntity<Void> updateQuizStatus(@PathVariable Long quizId, @RequestParam String status) {
        adminService.updateQuizStatus(quizId, status);
        return ResponseEntity.noContent().build();
    }
}
