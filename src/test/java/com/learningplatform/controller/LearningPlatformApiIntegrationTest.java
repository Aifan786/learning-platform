package com.learningplatform.controller;

import com.learningplatform.dto.CourseRequest;
import com.learningplatform.entity.Course;
import com.learningplatform.entity.CourseStatus;
import com.learningplatform.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class LearningPlatformApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createCourseShouldReturn201() throws Exception {
        System.out.println("Test started: create course API");

        CourseRequest request = new CourseRequest();
        request.setTitle("Java Basics");
        request.setDescription("Learn core java");
        request.setStatus(CourseStatus.PUBLISHED);

        String requestBody = objectMapper.writeValueAsString(request);

        System.out.println("Request body: " + requestBody);

        MvcResult result = mockMvc.perform(post("/api/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.title").value("Java Basics"))
                .andExpect(jsonPath("$.status").value("PUBLISHED"))
                .andReturn();

        System.out.println("Response status: " + result.getResponse().getStatus());
        System.out.println("Response body: " + result.getResponse().getContentAsString());
    }

    @Test
    void getCourseById_shouldReturnCourseDetails() throws Exception {
        System.out.println("Test started: get course by id Api");

        // saving a course directly in the test database
        Course course = new Course();
        course.setTitle("Spring Boot Course");
        course.setDescription("Build REST APIs");
        course.setStatus(CourseStatus.PUBLISHED);
        Course savedCourse = courseRepository.save(course);
        System.out.println("Course saved in test database with id: " + savedCourse.getId());

        MvcResult result = mockMvc.perform(get("/api/courses/" + savedCourse.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedCourse.getId()))
                .andExpect(jsonPath("$.title").value("Spring Boot Course"))
                .andExpect(jsonPath("$.status").value("PUBLISHED"))
                .andReturn();

        System.out.println("Response body: " + result.getResponse().getStatus());
    }
}