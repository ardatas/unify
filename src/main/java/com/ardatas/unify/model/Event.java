package com.ardatas.unify.model;

import com.ardatas.unify.EventTopic;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Event {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Enumerated(EnumType.STRING)
    private EventTopic topic;

    private String location;
    private String description;
    private LocalDateTime eventDate;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User createdBy;
    private Integer maxParticipants;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Event(String title, EventTopic topic, String location, String description, LocalDateTime eventDate, User createdBy, Integer maxParticipants) {
        this.title = title;
        this.topic = topic;
        this.location = location;
        this.description = description;
        this.eventDate = eventDate;
        this.createdBy = createdBy;
        this.maxParticipants = maxParticipants;
    }
}
