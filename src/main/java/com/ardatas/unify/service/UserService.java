package com.ardatas.unify.service;

import com.ardatas.unify.dto.CreateUserRecord;
import com.ardatas.unify.dto.UserRecord;
import com.ardatas.unify.model.User;
import com.ardatas.unify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user =  userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User with username " + username + " does not exist!"));

        // Later, make use User implement Userdetails
        // and override methods
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .build();
    }

    public static User toEntity(CreateUserRecord userRecord) {
        return new User(userRecord.name(),
                userRecord.email(),
                userRecord.username(),
                userRecord.password(),
                userRecord.university(),
                userRecord.course());
    }

    public static UserRecord toRecord (User entity) {
        return new UserRecord(entity.getName(),
                entity.getEmail(),
                entity.getUsername(),
                entity.getUniversity(),
                entity.getCourse());
    }

    public boolean doesUsernameExist(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean doesEmailExist(String email) {
        return userRepository.existsByEmail(email);
    }

    // replace generic runtime excpetion with specific exceptions
    public UserRecord registerUser(CreateUserRecord userRecord) {
        if (doesUsernameExist(userRecord.username())) {
            throw new RuntimeException("Username already taken");
        }
        if (doesEmailExist(userRecord.email())) {
            throw new RuntimeException("Email already taken");
        }

        User entityUser = toEntity(userRecord);
        entityUser.setPassword(passwordEncoder.encode(userRecord.password()));
        userRepository.save(entityUser);
        return toRecord(entityUser);
    }

}
