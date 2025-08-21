package com.college.learningplatform.mapper;

import com.college.learningplatform.dto.EnrollmentDTO;
import com.college.learningplatform.entity.Enrollment;

public class EnrollmentMapper {
    public static EnrollmentDTO toDTO(Enrollment enrollment) {
        EnrollmentDTO dto = new EnrollmentDTO();
        dto.setId(enrollment.getId());
        if (enrollment.getUser() != null) dto.setUserId(enrollment.getUser().getId());
        if (enrollment.getCourse() != null) dto.setCourseId(enrollment.getCourse().getId());
        return dto;
    }
}
