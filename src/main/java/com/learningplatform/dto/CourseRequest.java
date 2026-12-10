package com.learningplatform.dto;

import com.learningplatform.entity.CourseStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CourseRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 150, message = "Title must not be more than 150 characters")
    private String title;

    @Size(max = 1000, message = "Description must not be more than 1000 characters")
    private String description;

    // optional, DRAFT is used when not sent
    private CourseStatus status;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public void setStatus(CourseStatus status) {
        this.status = status;
    }
}
