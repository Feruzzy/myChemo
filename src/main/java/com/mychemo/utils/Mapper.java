package com.mychemo.utils;

import com.mychemo.data.models.User;
import com.mychemo.dtos.requests.RegisterUserRequest;

public class Mapper {
    public static User mapToUser(RegisterUserRequest registerUserRequest) {
        User user = new User();

        if (registerUserRequest.getUsername() != null) {
            user.setUsername(registerUserRequest.getUsername().toLowerCase());
        } else {
            user.setUsername(null);
        }

        user.setPassword(registerUserRequest.getPassword());
        user.setFullName(registerUserRequest.getFullName());
        return user;
    }
}

