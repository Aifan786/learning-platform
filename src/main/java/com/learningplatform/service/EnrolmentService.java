package com.learningplatform.service;

import com.learningplatform.dto.EnrolmentRequest;
import com.learningplatform.dto.EnrolmentResponse;
import com.learningplatform.entity.Cohort;
import com.learningplatform.entity.CohortStatus;
import com.learningplatform.entity.Enrolment;
import com.learningplatform.exception.BadRequestException;
import com.learningplatform.exception.DuplicateEnrolmentException;
import com.learningplatform.exception.ResourceNotFoundException;
import com.learningplatform.repository.CohortRepository;
import com.learningplatform.repository.EnrolmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EnrolmentService {

    private final EnrolmentRepository enrolmentRepository;
    private final CohortRepository cohortRepository;

    public EnrolmentService(EnrolmentRepository enrolmentRepository, CohortRepository cohortRepository) {
        this.enrolmentRepository = enrolmentRepository;
        this.cohortRepository = cohortRepository;
    }

    @Transactional
    public EnrolmentResponse enrolLearner(EnrolmentRequest request) {
        Cohort cohort = cohortRepository.findById(request.getCohortId())
                .orElseThrow(() -> new ResourceNotFoundException("Cohort not found with id " + request.getCohortId()));

        if (cohort.getStatus() == CohortStatus.CLOSED) {
            throw new BadRequestException("Enrolment is closed because this cohort is completed");
        }

        String email = request.getLearnerEmail().trim().toLowerCase();

        if (enrolmentRepository.existsByCohortIdAndLearnerEmail(cohort.getId(), email)) {
            throw new DuplicateEnrolmentException("Learner is already enrolled in this cohort");
        }

        Enrolment enrolment = new Enrolment();
        enrolment.setCohort(cohort);
        enrolment.setLearnerName(request.getLearnerName());
        enrolment.setLearnerEmail(email);

        Enrolment savedEnrolment = enrolmentRepository.save(enrolment);
        return mapToResponse(savedEnrolment);
    }

    private EnrolmentResponse mapToResponse(Enrolment enrolment) {
        EnrolmentResponse response = new EnrolmentResponse();
        response.setId(enrolment.getId());
        response.setCohortId(enrolment.getCohort().getId());
        response.setLearnerName(enrolment.getLearnerName());
        response.setLearnerEmail(enrolment.getLearnerEmail());
        response.setEnrolledAt(enrolment.getEnrolledAt());
        return response;
    }
}
