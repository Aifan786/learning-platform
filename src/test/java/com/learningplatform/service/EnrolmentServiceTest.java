package com.learningplatform.service;

import com.learningplatform.dto.EnrolmentRequest;
import com.learningplatform.dto.EnrolmentResponse;
import com.learningplatform.entity.Cohort;
import com.learningplatform.entity.CohortStatus;
import com.learningplatform.entity.Enrolment;
import com.learningplatform.exception.DuplicateEnrolmentException;
import com.learningplatform.exception.ResourceNotFoundException;
import com.learningplatform.repository.CohortRepository;
import com.learningplatform.repository.EnrolmentRepository;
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
class EnrolmentServiceTest {

    @Mock
    private EnrolmentRepository enrolmentRepository;

    @Mock
    private CohortRepository cohortRepository;

    @InjectMocks
    private EnrolmentService enrolmentService;

    @Test
    void enrolLearnerShouldSaveEnrolmentWhenRequestIsValid() {
        // request from the learner (email has capital letters)
        EnrolmentRequest request = new EnrolmentRequest();
        request.setCohortId(1L);
        request.setLearnerName("Aifan");
        request.setLearnerEmail("aifan@test.com");

        Cohort cohort = new Cohort();
        cohort.setId(1L);
        cohort.setStatus(CohortStatus.UPCOMING);

        // enrolment which the repository will return after save
        Enrolment savedEnrolment = new Enrolment();
        savedEnrolment.setId(10L);
        savedEnrolment.setCohort(cohort);
        savedEnrolment.setLearnerName("Aifan");
        savedEnrolment.setLearnerEmail("aifan@test.com");

        when(cohortRepository.findById(1L)).thenReturn(Optional.of(cohort));
        when(enrolmentRepository.existsByCohortIdAndLearnerEmail(1L, "aifan@test.com")).thenReturn(false);
        when(enrolmentRepository.save(any(Enrolment.class))).thenReturn(savedEnrolment);

        EnrolmentResponse response = enrolmentService.enrolLearner(request);

        assertEquals(10L, response.getId());
        assertEquals(1L, response.getCohortId());
        assertEquals("aifan@test.com", response.getLearnerEmail());
    }

    @Test
    void enrolLearnerShouldThrowExceptionWhenLearnerAlreadyEnrolled() {
        EnrolmentRequest request = new EnrolmentRequest();
        request.setCohortId(1L);
        request.setLearnerName("Aifan");
        request.setLearnerEmail("aifan@test.com");

        Cohort cohort = new Cohort();
        cohort.setId(1L);
        cohort.setStatus(CohortStatus.UPCOMING);

        when(cohortRepository.findById(1L)).thenReturn(Optional.of(cohort));
        // learner is already present in this cohort
        when(enrolmentRepository.existsByCohortIdAndLearnerEmail(1L, "aifan@test.com")).thenReturn(true);

        assertThrows(DuplicateEnrolmentException.class, () -> enrolmentService.enrolLearner(request));
    }

    @Test
    void enrolLearnerShouldThrowExceptionWhenCohortNotFound() {
        EnrolmentRequest request = new EnrolmentRequest();
        request.setCohortId(90L);
        request.setLearnerName("Aifan");
        request.setLearnerEmail("aifan@test.com");

        when(cohortRepository.findById(90L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> enrolmentService.enrolLearner(request));
    }
}