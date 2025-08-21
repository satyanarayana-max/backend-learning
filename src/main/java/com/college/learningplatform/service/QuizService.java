package com.college.learningplatform.service;

import com.college.learningplatform.dto.QuizDTO;
import com.college.learningplatform.dto.QuestionDTO;
import com.college.learningplatform.entity.Quiz;
import com.college.learningplatform.entity.Question;
import com.college.learningplatform.entity.Course;
import com.college.learningplatform.repository.QuizRepository;
import com.college.learningplatform.repository.QuestionRepository;
import com.college.learningplatform.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.college.learningplatform.mapper.QuizMapper;

@Service
public class QuizService {
    @Autowired
    private QuizRepository quizRepository;
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private CourseRepository courseRepository;

    public List<QuizDTO> getQuizzesByCourse(Long courseId) {
        return quizRepository.findByCourseId(courseId).stream().map(QuizMapper::toDTO).collect(Collectors.toList());
    }

    public QuizDTO getQuizById(Long id) {
        return quizRepository.findById(id).map(QuizMapper::toDTO).orElse(null);
    }

    public QuizDTO createQuiz(QuizDTO dto) {
        Quiz quiz = new Quiz();
        quiz.setTitle(dto.getTitle());
        if (dto.getCourseId() != null) {
            Optional<Course> course = courseRepository.findById(dto.getCourseId());
            course.ifPresent(quiz::setCourse);
        }
        quiz = quizRepository.save(quiz);
        if (dto.getQuestions() != null) {
            for (com.college.learningplatform.dto.QuestionDTO qdto : dto.getQuestions()) {
                com.college.learningplatform.entity.Question q = new com.college.learningplatform.entity.Question();
                q.setText(qdto.getText());
                q.setOptions(qdto.getOptions());
                q.setAnswer(qdto.getAnswer());
                q.setQuiz(quiz);
                questionRepository.save(q);
            }
        }
        return QuizMapper.toDTO(quizRepository.findById(quiz.getId()).get());
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

    // Mapping now handled by QuizMapper
}
