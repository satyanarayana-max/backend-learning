package com.college.learningplatform.controller;

import com.college.learningplatform.dto.PerformanceDTO;
import com.college.learningplatform.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/performance")
public class PerformanceController {
    @Autowired
    private PerformanceService performanceService;

    @GetMapping("/user/{userId}")
    public List<PerformanceDTO> getPerformanceByUser(@PathVariable Long userId) {
        return performanceService.getPerformanceByUser(userId);
    }

    @GetMapping("/quiz/{quizId}")
    public List<PerformanceDTO> getPerformanceByQuiz(@PathVariable Long quizId) {
        return performanceService.getPerformanceByQuiz(quizId);
    }

    @PostMapping
    public ResponseEntity<PerformanceDTO> savePerformance(@RequestBody PerformanceDTO dto) {
        return ResponseEntity.ok(performanceService.savePerformance(dto));
    }
}
