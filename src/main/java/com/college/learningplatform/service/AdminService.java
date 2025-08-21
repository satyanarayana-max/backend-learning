package com.college.learningplatform.service;

import com.college.learningplatform.dto.UserDTO;
import com.college.learningplatform.entity.User;
import com.college.learningplatform.entity.Role;
import com.college.learningplatform.repository.UserRepository;
import com.college.learningplatform.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdminService {
    @Autowired
    private com.college.learningplatform.repository.CourseRepository courseRepository;
    @Autowired
    private com.college.learningplatform.repository.VideoRepository videoRepository;
    @Autowired
    private com.college.learningplatform.repository.QuizRepository quizRepository;

    public void updateCourseStatus(Long courseId, String status) {
        courseRepository.findById(courseId).ifPresent(course -> {
            course.setStatus(status);
            courseRepository.save(course);
        });
    }

    public void updateVideoStatus(Long videoId, String status) {
        videoRepository.findById(videoId).ifPresent(video -> {
            video.setStatus(status);
            videoRepository.save(video);
        });
    }

    public void updateQuizStatus(Long quizId, String status) {
        quizRepository.findById(quizId).ifPresent(quiz -> {
            quiz.setStatus(status);
            quizRepository.save(quiz);
        });
    }
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public void setUserEnabled(Long userId, boolean enabled) {
        Optional<User> userOpt = userRepository.findById(userId);
        userOpt.ifPresent(user -> {
            user.setEnabled(enabled);
            userRepository.save(user);
        });
    }

    public void updateUserRole(Long userId, String roleName) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            Role role = roleRepository.findByName(roleName).orElseGet(() -> {
                Role r = new Role();
                r.setName(roleName);
                return roleRepository.save(r);
            });
            user.getRoles().clear();
            user.getRoles().add(role);
            userRepository.save(user);
        }
    }

    private UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setEnabled(user.isEnabled());
        return dto;
    }
}
