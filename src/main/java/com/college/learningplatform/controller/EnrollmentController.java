package com.college.learningplatform.controller;

import com.college.learningplatform.dto.EnrollmentDTO;
import com.college.learningplatform.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping
    public ResponseEntity<EnrollmentDTO> enroll(@RequestParam Long userId, @RequestParam Long courseId) {
        return ResponseEntity.ok(enrollmentService.enroll(userId, courseId));
    }

    @GetMapping("/user/{userId}")
    public List<EnrollmentDTO> getEnrollmentsByUser(@PathVariable Long userId) {
        return enrollmentService.getEnrollmentsByUser(userId);
    }

    @GetMapping("/course/{courseId}")
    public List<EnrollmentDTO> getEnrollmentsByCourse(@PathVariable Long courseId) {
        return enrollmentService.getEnrollmentsByCourse(courseId);
    }

    @DeleteMapping
    public ResponseEntity<Void> unenroll(@RequestParam Long userId, @RequestParam Long courseId) {
        enrollmentService.unenroll(userId, courseId);
        return ResponseEntity.noContent().build();
    }
}
