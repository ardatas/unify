package com.ardatas.unify.model;

import com.ardatas.unify.dto.EventRecord;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.awt.*;
import java.time.LocalDateTime;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String username;
    private String password;
    private String university;
    private String course;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.setRole(Role.USER); // default role
    }

    public User(String name, String email, String username, String password, String university, String course) {
        this.name = name;
        this.email = email;
        this.username = username;
        this.password = password;
        this.university = university;
        this.course = course;

    }
}
