package com.mychemo.services;

import com.mychemo.data.models.User;
import com.mychemo.data.repositories.UserRepository;
import com.mychemo.dtos.reponses.RegisterUserResponse;
import com.mychemo.dtos.requests.RegisterUserRequest;
import com.mychemo.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    @Autowired
    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public RegisterUserResponse registerChemist(RegisterUserRequest request) {
        if (request.getUsername() == null || request.getUsername().equals("")) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        String normalizedUsername = request.getUsername().toLowerCase();

        if (userRepository.findByUsername(normalizedUsername) != null) {
            throw new IllegalArgumentException("User with this username already exists");
        }

        User user = Mapper.mapToUser(request);
        userRepository.save(user);

        return new RegisterUserResponse("Registration successful for chemist: " + user.getFullName());
    }

    @Override
    public String login(String username, String password) {
        if (username == null || password == null) {
            return "Invalid credentials";
        }

        User user = userRepository.findByUsername(username.toLowerCase());

        if (user != null && user.getPassword().equals(password)) {
            return "Login successful";
        }
        return "Invalid credentials";
    }

    @Override
    public String logout(String username) {
        if (username == null || username.equals("")) {
            return "Invalid username";
        }
        User user = userRepository.findByUsername(username.toLowerCase());
        if (user != null) {
            return "Logout successful";
        }
        return "User not found";
    }
}
