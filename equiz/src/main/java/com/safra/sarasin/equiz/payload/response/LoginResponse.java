package com.safra.sarasin.equiz.payload.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    public LoginResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    private boolean success;
    private String message;
    private String username;
    private List<String> roles;

}