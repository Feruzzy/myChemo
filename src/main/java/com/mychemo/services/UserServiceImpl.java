package com.mychemo.services;

import com.mychemo.data.models.User;
import com.mychemo.data.repositories.UserRepository;
import com.mychemo.dtos.reponses.RegisterUserResponse;
import com.mychemo.dtos.requests.RegisterUserRequest;
import com.mychemo.utils.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public RegisterUserResponse registerUser(RegisterUserRequest request) {
        if (request == null || request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            return new RegisterUserResponse("Username cannot be empty");
        }

        String normalizedUsername = request.getUsername().toLowerCase();

        if (userRepository.findByUsername(normalizedUsername) != null) {
            return new RegisterUserResponse("User with this username already exists");
        }

        User user = Mapper.mapToUser(request);
        userRepository.save(user);

        return new RegisterUserResponse("Registration successful for user: " + user.getFullName());
    }

    @Override
    public User findByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }
        return userRepository.findByUsername(username.toLowerCase());
    }

    @Override
    public User findById(long id) {
        Optional<User> userOptional = userRepository.findById(String.valueOf(id));
        return userOptional.orElse(null);
    }

    @Override
    public String deleteUser(long id) {
        String stringId = String.valueOf(id);
        if (!userRepository.existsById(stringId)) {
            return "User with this id does not exist";
        }
        userRepository.deleteById(stringId);
        return "User with this id has been deleted";
    }

    @Override
    public long count() {
        return userRepository.count();
    }
}
