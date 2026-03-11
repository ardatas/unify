package com.ardatas.unify.dto;

import com.ardatas.unify.model.Event;
import com.ardatas.unify.model.User;

public record ParticipantRecord (User user, Event event) {
}
