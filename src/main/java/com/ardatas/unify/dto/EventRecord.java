package com.ardatas.unify.dto;

import com.ardatas.unify.EventTopic;
import com.ardatas.unify.model.Event;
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
) {
    public static EventRecord from(Event event) {
        return new EventRecord(event.getId(),
                event.getTitle(), event.getTopic(),
                event.getLocation(), event.getDescription(),
                event.getEventDate(), UserRecord.from(event.getCreatedBy()),
                event.getMaxParticipants(), event.getCreatedAt());
    }
}
