package com.mychemo.services;

import com.mychemo.data.models.User;
import com.mychemo.dtos.reponses.RegisterUserResponse;
import com.mychemo.dtos.requests.RegisterUserRequest;

public interface UserService {
    RegisterUserResponse registerUser(RegisterUserRequest registerUserRequest);
    User findByUsername(String username);
    User findById(long id);
    String deleteUser(long id);
    long count();

}


