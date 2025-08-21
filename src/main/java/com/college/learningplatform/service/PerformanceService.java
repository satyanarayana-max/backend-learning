package com.college.learningplatform.service;

import com.college.learningplatform.dto.PerformanceDTO;
import com.college.learningplatform.entity.Performance;
import com.college.learningplatform.entity.User;
import com.college.learningplatform.entity.Quiz;
import com.college.learningplatform.repository.PerformanceRepository;
import com.college.learningplatform.repository.UserRepository;
import com.college.learningplatform.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.college.learningplatform.mapper.PerformanceMapper;

@Service
public class PerformanceService {
    @Autowired
    private com.college.learningplatform.service.EmailService emailService;
    @Autowired
    private PerformanceRepository performanceRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private QuizRepository quizRepository;

    public List<PerformanceDTO> getPerformanceByUser(Long userId) {
        return performanceRepository.findByUserId(userId).stream().map(PerformanceMapper::toDTO).collect(Collectors.toList());
    }

    public List<PerformanceDTO> getPerformanceByQuiz(Long quizId) {
        return performanceRepository.findByQuizId(quizId).stream().map(PerformanceMapper::toDTO).collect(Collectors.toList());
    }

    public PerformanceDTO savePerformance(PerformanceDTO dto) {
        Performance perf = new Performance();
        perf.setScore(dto.getScore());
        Optional<User> user = userRepository.findById(dto.getUserId());
        Optional<Quiz> quiz = quizRepository.findById(dto.getQuizId());
        user.ifPresent(perf::setUser);
        quiz.ifPresent(perf::setQuiz);
        Performance saved = performanceRepository.save(perf);
        // Send notification
        if (user.isPresent() && quiz.isPresent()) {
            emailService.sendQuizResultNotification(user.get().getEmail(), quiz.get().getTitle(), dto.getScore());
        }
        return PerformanceMapper.toDTO(saved);
    }

    // Mapping now handled by PerformanceMapper
}
