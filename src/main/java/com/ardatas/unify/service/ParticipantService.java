package com.ardatas.unify.service;

import com.ardatas.unify.dto.CreateEventRecord;
import com.ardatas.unify.dto.EventRecord;
import com.ardatas.unify.dto.ParticipantRecord;
import com.ardatas.unify.dto.UserRecord;
import com.ardatas.unify.exception.EventNotFoundException;
import com.ardatas.unify.exception.ParticipantException;
import com.ardatas.unify.model.Event;
import com.ardatas.unify.model.Participant;
import com.ardatas.unify.model.User;
import com.ardatas.unify.repository.EventRepository;
import com.ardatas.unify.repository.ParticipantRepository;
import jakarta.servlet.http.Part;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.ParameterLabelException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final EventRepository eventRepository;
    private final EventService eventService;

    public void join(User user, Long eventId) {
        // check first if the user is already joined
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException("The event you tried to join does not exist."));
        if (participantRepository.existsByUserAndEvent(user, event)) throw new ParticipantException("You are already in this event.");
        if(Objects.equals(event.getMaxParticipants(), participantRepository.countAllByEventId(eventId))) throw new ParticipantException("This event is full.");
        Participant participant = new Participant(user, event);
        participantRepository.save(participant);
    }

    public void leave(User user, Long eventId) {
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException("The event you tried to leave does not exist."));
        if (!participantRepository.existsByUserAndEvent(user, event)) throw new ParticipantException("You are not part of this event.");
        participantRepository.deleteParticipantByUserIdAndEventId(user.getId(), eventId);
    }

    public Page<EventRecord> getJoinedEvents(Pageable pageable, User currentUser) {
        Page<Participant> participants = participantRepository.findAllByUser(currentUser, pageable);

        return participants.map(participant -> EventRecord.from(participant.getEvent()));
    }
}
