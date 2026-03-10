package com.ardatas.unify.repository;


import com.ardatas.unify.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Integer> {

}

