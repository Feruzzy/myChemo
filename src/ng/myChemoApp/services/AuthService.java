package ng.myChemo.services;

import ng.myChemo.dtos.reponses.RegisterUserResponse;
import ng.myChemo.dtos.requests.RegisterUserRequest;

public interface AuthService {
    String login(String username, String password);
    RegisterUserResponse registerChemist(RegisterUserRequest request);
    String logout(String username);
}