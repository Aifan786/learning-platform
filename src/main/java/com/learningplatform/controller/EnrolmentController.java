package com.learningplatform.controller;

import com.learningplatform.dto.EnrolmentRequest;
import com.learningplatform.dto.EnrolmentResponse;
import com.learningplatform.service.EnrolmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrolments")
@RequiredArgsConstructor
@Tag(name = "Enrolments", description = "Learner enrolment APIs")
public class EnrolmentController {

    @Autowired
    private final EnrolmentService enrolmentService;

    @PostMapping
    @Operation(summary = "Enrol a learner in a cohort")
    public ResponseEntity<EnrolmentResponse> enrolLearner(@Valid @RequestBody EnrolmentRequest request) {
        EnrolmentResponse response = enrolmentService.enrolLearner(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
