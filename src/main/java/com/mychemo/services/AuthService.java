package com.mychemo.services;

import com.mychemo.dtos.reponses.RegisterUserResponse;
import com.mychemo.dtos.requests.RegisterUserRequest;

public interface AuthService {
    String login(String username, String password);
    RegisterUserResponse registerChemist(RegisterUserRequest request);
    String logout(String username);
}