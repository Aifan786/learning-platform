package com.learningplatform.service;

import com.learningplatform.dto.CourseRequest;
import com.learningplatform.dto.CourseResponse;
import com.learningplatform.dto.PageResponse;
import com.learningplatform.entity.Course;
import com.learningplatform.entity.CourseStatus;
import com.learningplatform.exception.ResourceNotFoundException;
import com.learningplatform.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional
    public CourseResponse createCourse(CourseRequest request) {
        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setStatus(request.getStatus() != null ? request.getStatus() : CourseStatus.DRAFT);

        Course savedCourse = courseRepository.save(course);
        System.out.println("Course: "+ savedCourse);
        return mapToResponse(savedCourse);
    }

    @Transactional(readOnly = true)
    public PageResponse<CourseResponse> getPublishedCourses(Pageable pageable) {
        Page<CourseResponse> page = courseRepository
                .findByStatus(CourseStatus.PUBLISHED, pageable)
                .map(this::mapToResponse);
        return new PageResponse<>(page);
    }

    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id) {
        return mapToResponse(findCourse(id));
    }

    @Transactional
    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course course = findCourse(id);
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        if (request.getStatus() != null) {
            course.setStatus(request.getStatus());
        }

        Course updatedCourse = courseRepository.save(course);
        return mapToResponse(updatedCourse);
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = findCourse(id);
        courseRepository.delete(course);
    }

    private Course findCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + id));
    }

    private CourseResponse mapToResponse(Course course) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setTitle(course.getTitle());
        response.setDescription(course.getDescription());
        response.setStatus(course.getStatus());
        response.setCreatedAt(course.getCreatedAt());
        return response;
    }
}
