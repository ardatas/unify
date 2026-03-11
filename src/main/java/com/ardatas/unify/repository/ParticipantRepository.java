package com.ardatas.unify.repository;

import com.ardatas.unify.dto.EventRecord;
import com.ardatas.unify.model.Event;
import com.ardatas.unify.model.Participant;
import com.ardatas.unify.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipantRepository extends JpaRepository<Participant, Long> {

    @Transactional
    void deleteParticipantByUserIdAndEventId(Long userId, Long eventId);
    boolean existsByUserAndEvent(User user, Event event);
    Integer countAllByEventId(Long eventId);

    Page<Participant> findAllByUser(User user, Pageable pageable);
}
