package com.ardatas.unify.dto;

import com.ardatas.unify.model.User;

public record UserRecord(String name,
                         String email,
                         String username,
                         String university,
                         String course) {

    public static UserRecord from(User user) {
        return new UserRecord(user.getName(), user.getEmail(),
                user.getUsername(), user.getUniversity(), user.getCourse());
    }

}
