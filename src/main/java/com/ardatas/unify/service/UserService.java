package com.ardatas.unify.service;

import com.ardatas.unify.dto.CreateUserRecord;
import com.ardatas.unify.dto.UserRecord;
import com.ardatas.unify.model.User;
import com.ardatas.unify.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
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
                .roles(user.getRole().name())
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

    public UserRecord registerUser(CreateUserRecord userRecord) {
        if (doesUsernameExist(userRecord.username())) {
            throw new BadCredentialsException("Username already taken");
        }
        if (doesEmailExist(userRecord.email())) {
            throw new BadCredentialsException("Email already taken");
        }

        User entityUser = toEntity(userRecord);
        entityUser.setPassword(passwordEncoder.encode(userRecord.password()));
        userRepository.save(entityUser);
        return UserRecord.from(entityUser);
    }

    public boolean doesUsernameExist(String username) {
        return userRepository.existsByUsername(username);
    }

    public boolean doesEmailExist(String email) {
        return userRepository.existsByEmail(email);
    }


}
