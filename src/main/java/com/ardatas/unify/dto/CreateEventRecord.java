package com.ardatas.unify.dto;

import com.ardatas.unify.EventTopic;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record CreateEventRecord(
        @NotBlank(message = "Title is required")
        @Size(max = 64, message = "Title must be under 64 characters")
        String title,

        @NotNull(message = "Topic is required")
        EventTopic topic,

        @NotBlank(message = "Location is required")
        String location,

        @Size(max = 300, message = "Description must be under 300 characters")
        String description,

        @NotNull(message = "Event date is required")
        @Future(message = "Event date must be in the future")
        LocalDateTime eventDate,

        @NotBlank(message = "Creator name is required")
        String createdBy,

        @Min(value = 2, message = "Must allow at least 2 participants")
        @Max(value = 200, message = "Cannot exceed 200 participants")
        Integer maxParticipants
) {}