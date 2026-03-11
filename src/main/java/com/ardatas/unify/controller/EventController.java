package com.ardatas.unify.controller;

import com.ardatas.unify.EventTopic;
import com.ardatas.unify.dto.CreateEventRecord;
import com.ardatas.unify.dto.EventRecord;
import com.ardatas.unify.model.User;
import com.ardatas.unify.repository.EventRepository;
import com.ardatas.unify.repository.UserRepository;
import com.ardatas.unify.service.EventService;
import com.ardatas.unify.service.ParticipantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {


    private final EventService eventService;
    private final ParticipantService participantService;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventRecord createEvent(@Valid @RequestBody CreateEventRecord eventRecord,
                                   @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = getUser(userDetails);
        return eventService.createEvent(eventRecord, currentUser);
    }

    @GetMapping("/{id}")
    public EventRecord getEvent(@PathVariable Long id) {
        return eventService.getEventById(id);
    }

    @GetMapping("/joined")
    public Page<EventRecord> getJoinedEvents(Pageable pageable, @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = getUser(userDetails);
        return participantService.getJoinedEvents(pageable, currentUser);
    }

    @GetMapping
    public Page<EventRecord> getAllEvents(Pageable pageable, @RequestParam(required = false)EventTopic topic) {
        return eventService.getAllEvents(pageable, topic);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEventById(id);
    }

    @PostMapping("/{id}/join")
    @ResponseStatus(HttpStatus.CREATED)
    public void join(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = getUser(userDetails);
        participantService.join(currentUser, id);
    }

    @DeleteMapping("/{id}/leave")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void leave(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        User currentUser = getUser(userDetails);
        participantService.leave(currentUser, id);
    }

    @GetMapping("/my-events")
    @ResponseStatus(HttpStatus.OK)
    public Page<EventRecord> getCreatedEvents(@AuthenticationPrincipal UserDetails userDetails, Pageable pageable) {
        User currentUser = getUser(userDetails);
        return eventRepository.findAllByCreatedBy(currentUser, pageable)
                .map(EventRecord::from);
    }

    private User getUser(UserDetails userDetails) throws UsernameNotFoundException {
        return  userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
