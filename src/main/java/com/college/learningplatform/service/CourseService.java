package com.college.learningplatform.service;

import com.college.learningplatform.dto.CourseDTO;
import com.college.learningplatform.entity.Course;
import com.college.learningplatform.entity.User;
import com.college.learningplatform.repository.CourseRepository;
import com.college.learningplatform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.college.learningplatform.mapper.CourseMapper;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private UserRepository userRepository;

    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll().stream().map(CourseMapper::toDTO).collect(Collectors.toList());
    }

    public CourseDTO getCourseById(Long id) {
        return courseRepository.findById(id).map(CourseMapper::toDTO).orElse(null);
    }

    public CourseDTO createCourse(CourseDTO dto) {
        Course course = new Course();
        course.setTitle(dto.getTitle());
        course.setDescription(dto.getDescription());
        if (dto.getCreatedById() != null) {
            Optional<User> user = userRepository.findById(dto.getCreatedById());
            user.ifPresent(course::setCreatedBy);
        }
        return CourseMapper.toDTO(courseRepository.save(course));
    }

    public CourseDTO updateCourse(Long id, CourseDTO dto) {
        Optional<Course> opt = courseRepository.findById(id);
        if (opt.isPresent()) {
            Course course = opt.get();
            course.setTitle(dto.getTitle());
            course.setDescription(dto.getDescription());
            return CourseMapper.toDTO(courseRepository.save(course));
        }
        return null;
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    // Mapping now handled by CourseMapper
}
