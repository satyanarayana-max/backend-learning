package com.college.learningplatform.service;

import com.college.learningplatform.dto.EnrollmentDTO;
import com.college.learningplatform.entity.Enrollment;
import com.college.learningplatform.entity.User;
import com.college.learningplatform.entity.Course;
import com.college.learningplatform.repository.EnrollmentRepository;
import com.college.learningplatform.repository.UserRepository;
import com.college.learningplatform.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.college.learningplatform.mapper.EnrollmentMapper;

@Service
public class EnrollmentService {
    @Autowired
    private com.college.learningplatform.service.EmailService emailService;
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CourseRepository courseRepository;

    public EnrollmentDTO enroll(Long userId, Long courseId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (userOpt.isEmpty() || courseOpt.isEmpty()) throw new RuntimeException("User or Course not found");
        Enrollment enrollment = new Enrollment();
        enrollment.setUser(userOpt.get());
        enrollment.setCourse(courseOpt.get());
        Enrollment saved = enrollmentRepository.save(enrollment);
        // Send notification
        emailService.sendEnrollmentNotification(userOpt.get().getEmail(), courseOpt.get().getTitle());
        return EnrollmentMapper.toDTO(saved);
    }

    public List<EnrollmentDTO> getEnrollmentsByUser(Long userId) {
        return enrollmentRepository.findByUserId(userId).stream().map(EnrollmentMapper::toDTO).collect(Collectors.toList());
    }

    public List<EnrollmentDTO> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId).stream().map(EnrollmentMapper::toDTO).collect(Collectors.toList());
    }

    public void unenroll(Long userId, Long courseId) {
        enrollmentRepository.deleteByUserIdAndCourseId(userId, courseId);
    }

    // Mapping now handled by EnrollmentMapper
}
