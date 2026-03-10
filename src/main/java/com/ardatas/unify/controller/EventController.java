package com.ardatas.unify.controller;

import com.ardatas.unify.dto.CreateEventRecord;
import com.ardatas.unify.dto.EventRecord;
import com.ardatas.unify.service.EventService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public EventRecord createEvent(@Valid @RequestBody CreateEventRecord createEventRecord) {
        return null;
    }

}
