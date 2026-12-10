package com.learningplatform.service;

import com.learningplatform.dto.CohortRequest;
import com.learningplatform.dto.CohortResponse;
import com.learningplatform.entity.Cohort;
import com.learningplatform.entity.CohortStatus;
import com.learningplatform.entity.Course;
import com.learningplatform.exception.BadRequestException;
import com.learningplatform.exception.ResourceNotFoundException;
import com.learningplatform.repository.CohortRepository;
import com.learningplatform.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CohortService {

    private final CohortRepository cohortRepository;
    private final CourseRepository courseRepository;

    public CohortService(CohortRepository cohortRepository, CourseRepository courseRepository) {
        this.cohortRepository = cohortRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public CohortResponse createCohort(CohortRequest request) {
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new BadRequestException("End date must not be before start date");
        }

        Course course = findCourse(request.getCourseId());

        Cohort cohort = new Cohort();
        cohort.setCourse(course);
        cohort.setName(request.getName());
        cohort.setStartDate(request.getStartDate());
        cohort.setEndDate(request.getEndDate());
        cohort.setStatus(request.getStatus() != null ? request.getStatus() : CohortStatus.UPCOMING);

        Cohort savedCohort = cohortRepository.save(cohort);
        return mapToResponse(savedCohort);
    }

    @Transactional(readOnly = true)
    public List<CohortResponse> getCohortsByCourse(Long courseId) {
//        findCourse(courseId);

        List<Cohort> cohorts = cohortRepository.findByCourseId(courseId);
        List<CohortResponse> responseList = new ArrayList<>();

        for (Cohort cohort : cohorts) {
            CohortResponse response = mapToResponse(cohort);
//            System.out.println("response: "+ response.getName());
            responseList.add(response);
        }

        return responseList;
    }

    private Course findCourse(Long courseId) {
        return courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));
    }

    private CohortResponse mapToResponse(Cohort cohort) {
        CohortResponse response = new CohortResponse();
        response.setId(cohort.getId());
        response.setCourseId(cohort.getCourse().getId());
        response.setName(cohort.getName());
        response.setStartDate(cohort.getStartDate());
        response.setEndDate(cohort.getEndDate());
        response.setStatus(cohort.getStatus());
        response.setCreatedAt(cohort.getCreatedAt());
        return response;
    }
}
