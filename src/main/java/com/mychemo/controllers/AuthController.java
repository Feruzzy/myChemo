package com.mychemo.controllers;

import com.mychemo.dtos.reponses.RegisterUserResponse;
import com.mychemo.dtos.requests.RegisterUserRequest;
import com.mychemo.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> registerChemist(@RequestBody RegisterUserRequest request) {
        RegisterUserResponse response = authService.registerChemist(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login/{username}/{password}")
    public ResponseEntity<String> login(@PathVariable String username, @PathVariable String password) {
        String response = authService.login(username, password);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout/{username}")
    public ResponseEntity<String> logout(@PathVariable String username) {
        String response = authService.logout(username);
        return ResponseEntity.ok(response);
    }
}

