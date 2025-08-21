package com.college.learningplatform.mapper;

import com.college.learningplatform.dto.CourseDTO;
import com.college.learningplatform.entity.Course;

public class CourseMapper {
    public static CourseDTO toDTO(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setDescription(course.getDescription());
        if (course.getCreatedBy() != null) {
            dto.setCreatedById(course.getCreatedBy().getId());
        }
        return dto;
    }
}
