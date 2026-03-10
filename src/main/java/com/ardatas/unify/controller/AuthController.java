package com.ardatas.unify.controller;

import com.ardatas.unify.auth.JwtUtils;
import com.ardatas.unify.dto.AuthResponseRecord;
import com.ardatas.unify.dto.CreateUserRecord;
import com.ardatas.unify.dto.LoginRecord;
import com.ardatas.unify.dto.UserRecord;
import com.ardatas.unify.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserRecord register(@RequestBody @Valid CreateUserRecord user) {
        return userService.registerUser(user);
    }


    @PostMapping("/login")
    public AuthResponseRecord login(@RequestBody @Valid LoginRecord loginRecord) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRecord.username(), loginRecord.password()));
        String token = jwtUtils.generateToken(loginRecord.username());
        return new AuthResponseRecord(token, loginRecord.username());
    }
}
