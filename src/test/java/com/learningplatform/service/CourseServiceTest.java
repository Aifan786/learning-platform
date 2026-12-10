package com.learningplatform.service;

import com.learningplatform.dto.CourseRequest;
import com.learningplatform.dto.CourseResponse;
import com.learningplatform.entity.Course;
import com.learningplatform.entity.CourseStatus;
import com.learningplatform.exception.ResourceNotFoundException;
import com.learningplatform.repository.CourseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void createCourseShouldSaveCourseWithDraftStatusByDefault() {
        // request without status
        CourseRequest request = new CourseRequest();
        request.setTitle("Java Basics");
        request.setDescription("Learn core java");

        Course savedCourse = new Course();
        savedCourse.setId(1L);
        savedCourse.setTitle("Java Basics");
        savedCourse.setDescription("Learn core java");
        savedCourse.setStatus(CourseStatus.DRAFT);

        when(courseRepository.save(any(Course.class))).thenReturn(savedCourse);

        CourseResponse response = courseService.createCourse(request);

        assertEquals(1L, response.getId());
        assertEquals("Java Basics", response.getTitle());
        assertEquals(CourseStatus.DRAFT, response.getStatus());
    }

    @Test
    void getCourseByIdShouldReturnCourseWhenFound() {
        Course course = new Course();
        course.setId(2L);
        course.setTitle("Spring Boot");
        course.setStatus(CourseStatus.PUBLISHED);

        when(courseRepository.findById(2L)).thenReturn(Optional.of(course));

        CourseResponse response = courseService.getCourseById(2L);

        assertEquals(2L, response.getId());
        assertEquals("Spring Boot", response.getTitle());
        assertEquals(CourseStatus.PUBLISHED, response.getStatus());
    }

    @Test
    void getCourseByIdShouldThrowExceptionWhenCourseNotFound() {
        when(courseRepository.findById(30L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> courseService.getCourseById(30L));
    }
}