package com.college.learningplatform.mapper;

import com.college.learningplatform.dto.DashboardDTO;
import com.college.learningplatform.entity.StudentDashboard;

public class DashboardMapper {
    public static DashboardDTO toDTO(StudentDashboard dash) {
        DashboardDTO dto = new DashboardDTO();
        dto.setUserId(dash.getUser().getId());
        // Enrolled courses and other fields should be set in service for aggregation
        return dto;
    }
}
