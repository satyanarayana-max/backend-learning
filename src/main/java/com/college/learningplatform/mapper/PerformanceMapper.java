package com.college.learningplatform.mapper;

import com.college.learningplatform.dto.PerformanceDTO;
import com.college.learningplatform.entity.Performance;

public class PerformanceMapper {
    public static PerformanceDTO toDTO(Performance perf) {
        PerformanceDTO dto = new PerformanceDTO();
        dto.setId(perf.getId());
        if (perf.getUser() != null) dto.setUserId(perf.getUser().getId());
        if (perf.getQuiz() != null) dto.setQuizId(perf.getQuiz().getId());
        dto.setScore(perf.getScore());
        return dto;
    }
}
