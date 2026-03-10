package com.ardatas.unify.dto;

import com.ardatas.unify.EventTopic;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.NonNull;

import java.time.LocalDateTime;

public record EventRecord(
        Long id,
        String title,
        EventTopic topic,
        String location,
        String description,
        LocalDateTime eventDate,
        UserRecord createdBy,
        Integer maxParticipants,
        LocalDateTime createdAt
) {}
