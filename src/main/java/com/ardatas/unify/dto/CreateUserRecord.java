package com.ardatas.unify.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUserRecord (
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank @Size(min=4, max=9) String username,
        @NotBlank @Size(min=6, max=16) String password,
        @NotBlank String university,
        @NotBlank String course){}
