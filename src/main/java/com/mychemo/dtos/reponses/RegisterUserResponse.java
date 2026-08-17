package com.mychemo.dtos.reponses;


import lombok.Data;

@Data
public class RegisterUserResponse {
    private String message;
    private String username;
    private String password;

    public RegisterUserResponse(String message) {
        this.message = message;
    }

}
