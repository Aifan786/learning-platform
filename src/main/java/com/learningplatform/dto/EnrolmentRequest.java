package com.learningplatform.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class EnrolmentRequest {

    @NotNull(message = "Cohort id is required")
    private Long cohortId;

    @NotBlank(message = "Learner name is required")
    @Size(max = 100, message = "Learner name must not be more than 100 characters")
    private String learnerName;

    @NotBlank(message = "Learner email is required")
    @Email(message = "Learner email is not valid")
    private String learnerEmail;

    public Long getCohortId() {
        return cohortId;
    }

    public void setCohortId(Long cohortId) {
        this.cohortId = cohortId;
    }

    public String getLearnerName() {
        return learnerName;
    }

    public void setLearnerName(String learnerName) {
        this.learnerName = learnerName;
    }

    public String getLearnerEmail() {
        return learnerEmail;
    }

    public void setLearnerEmail(String learnerEmail) {
        this.learnerEmail = learnerEmail;
    }
}
