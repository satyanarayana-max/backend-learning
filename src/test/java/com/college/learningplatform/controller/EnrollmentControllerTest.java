package com.college.learningplatform.controller;

import com.college.learningplatform.dto.EnrollmentDTO;
import com.college.learningplatform.service.EnrollmentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EnrollmentController.class)
public class EnrollmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EnrollmentService enrollmentService;

    @Test
    public void testEnroll() throws Exception {
        EnrollmentDTO enrollmentDTO = new EnrollmentDTO();
        Mockito.when(enrollmentService.enroll(1L, 1L)).thenReturn(enrollmentDTO);

        mockMvc.perform(post("/api/enrollments")
                .param("userId", "1")
                .param("courseId", "1"))
                .andExpect(status().isOk());
    }

    @Test
    public void testGetEnrollmentsByUser() throws Exception {
        List<EnrollmentDTO> enrollments = Arrays.asList(new EnrollmentDTO(), new EnrollmentDTO());
        Mockito.when(enrollmentService.getEnrollmentsByUser(1L)).thenReturn(enrollments);

        mockMvc.perform(get("/api/enrollments/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.").isArray());
    }

    @Test
    public void testGetEnrollmentsByCourse() throws Exception {
        List<EnrollmentDTO> enrollments = Arrays.asList(new EnrollmentDTO(), new EnrollmentDTO());
        Mockito.when(enrollmentService.getEnrollmentsByCourse(1L)).thenReturn(enrollments);

        mockMvc.perform(get("/api/enrollments/course/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.").isArray());
    }

    @Test
    public void testUnenroll() throws Exception {
        Mockito.doNothing().when(enrollmentService).unenroll(1L, 1L);

        mockMvc.perform(delete("/api/enrollments")
                .param("userId", "1")
                .param("courseId", "1"))
                .andExpect(status().isNoContent());
    }
}
