package com.ardatas.unify.service;

import com.ardatas.unify.EventTopic;
import com.ardatas.unify.dto.CreateEventRecord;
import com.ardatas.unify.dto.EventRecord;
import com.ardatas.unify.dto.UserRecord;
import com.ardatas.unify.exception.EventNotFoundException;
import com.ardatas.unify.model.Event;
import com.ardatas.unify.model.User;
import com.ardatas.unify.repository.EventRepository;
import com.ardatas.unify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    // Convert methods

    private static Event toEntity(CreateEventRecord record, User currentUser) {
        return new Event(record.title(), record.topic(),
                record.location(), record.description(),
                record.eventDate(), currentUser, record.maxParticipants());
    }

    private static EventRecord toRecord(Event entity) {
        UserRecord userRecord = UserService.toRecord(entity.getCreatedBy());
        return new EventRecord(entity.getId(), entity.getTitle(),
                entity.getTopic(), entity.getLocation(), entity.getDescription(),
                entity.getEventDate(), userRecord, entity.getMaxParticipants(), entity.getCreatedAt());
    }

    // Business servic logic

    public EventRecord createEvent(CreateEventRecord eventRecord, User currentUser) {
        Event entity = toEntity(eventRecord, currentUser);
        Event savedEntity = eventRepository.save(entity);
        return toRecord(savedEntity);
    }

    public Page<EventRecord> getAllEvents(Pageable pageable, EventTopic eventTopic) {
        Page<Event> events = (eventTopic == null) ?
                eventRepository.findAll(pageable) :
                eventRepository.findByTopic(eventTopic, pageable);

        return events.map(EventService::toRecord);
    }

    public EventRecord getEventById(Long id) {
        Event entity = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException("Event with id " + id + " is not found!"));
        return toRecord(entity);
    }

    public void deleteEventById(Long id) {
        Event toDelete = eventRepository.findById(id).
                orElseThrow(() -> new EventNotFoundException("Event with id " + id + " is not found!"));
        eventRepository.delete(toDelete);
    }
}
