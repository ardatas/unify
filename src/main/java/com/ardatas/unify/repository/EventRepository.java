package com.ardatas.unify.repository;


import com.ardatas.unify.EventTopic;
import com.ardatas.unify.model.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {

    Page<Event> findByTopic(Pageable pageable, EventTopic eventTopic);
}

