package com.learningplatform.repository;

import com.learningplatform.entity.Cohort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CohortRepository extends JpaRepository<Cohort, Long> {

    List<Cohort> findByCourseId(Long courseId);
}
