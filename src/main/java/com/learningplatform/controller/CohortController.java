package com.learningplatform.controller;

import com.learningplatform.dto.CohortRequest;
import com.learningplatform.dto.CohortResponse;
import com.learningplatform.service.CohortService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Cohorts", description = "Cohort management APIs")
public class CohortController {

    private final CohortService cohortService;

    @PostMapping("/cohorts")
    @Operation(summary = "Create a cohort for a course")
    public ResponseEntity<CohortResponse> createCohort(@Valid @RequestBody CohortRequest request) {
        CohortResponse response = cohortService.createCohort(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/courses/{courseId}/cohorts")
    @Operation(summary = "List cohorts of a course")
    public ResponseEntity<List<CohortResponse>> getCohortsByCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(cohortService.getCohortsByCourse(courseId));
    }
}
