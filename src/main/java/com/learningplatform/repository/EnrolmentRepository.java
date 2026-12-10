package com.learningplatform.repository;

import com.learningplatform.entity.Enrolment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrolmentRepository extends JpaRepository<Enrolment, Long> {

    boolean existsByCohortIdAndLearnerEmail(Long cohortId, String learnerEmail);
}
