package com.ardatas.unify.service;

import com.ardatas.unify.dto.CreateEventRecord;
import com.ardatas.unify.dto.EventRecord;
import com.ardatas.unify.model.Event;
import com.ardatas.unify.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    private static Event toEntity(CreateEventRecord record) {
        return new Event(record.title(), record.topic(),
                record.location(), record.description(),
                record.eventDate(), record.createdBy(), record.maxParticipants());
    }

    private static EventRecord toRecord(Event entity) {
        return new EventRecord(entity.getId(), entity.getTitle(),
                entity.getTopic(), entity.getLocation(), entity.getDescription(),
                entity.getEventDate(), entity.getCreatedBy(), entity.getMaxParticipants(), entity.getCreatedAt());
    }
}
