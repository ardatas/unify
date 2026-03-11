package com.ardatas.unify.security;

import com.ardatas.unify.model.Event;
import com.ardatas.unify.model.User;
import com.ardatas.unify.repository.EventRepository;
import com.ardatas.unify.repository.UserRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service("eventSecurity")
@RequiredArgsConstructor
public class EventSecurityService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public boolean isCreator(Long id, String username) {
        Event event = eventRepository.getReferenceById(id);
        return event.getCreatedBy().getUsername().equals(username);
    }

    public boolean isParticipant(User user, User creator) {
        return user.equals(creator);
    }
}
