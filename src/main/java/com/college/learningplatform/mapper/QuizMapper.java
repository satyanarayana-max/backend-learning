package com.college.learningplatform.mapper;

import com.college.learningplatform.dto.QuizDTO;
import com.college.learningplatform.dto.QuestionDTO;
import com.college.learningplatform.entity.Quiz;
import com.college.learningplatform.entity.Question;
import java.util.stream.Collectors;

public class QuizMapper {
    public static QuizDTO toDTO(Quiz quiz) {
        QuizDTO dto = new QuizDTO();
        dto.setId(quiz.getId());
        dto.setTitle(quiz.getTitle());
        if (quiz.getCourse() != null) dto.setCourseId(quiz.getCourse().getId());
        if (quiz.getQuestions() != null) {
            dto.setQuestions(quiz.getQuestions().stream().map(QuizMapper::toDTO).collect(Collectors.toList()));
        }
        return dto;
    }
    public static QuestionDTO toDTO(Question q) {
        QuestionDTO dto = new QuestionDTO();
        dto.setId(q.getId());
        dto.setText(q.getText());
        dto.setOptions(q.getOptions());
        dto.setAnswer(q.getAnswer());
        return dto;
    }
}
