package com.safra.sarasin.equiz.controller;

import com.safra.sarasin.equiz.payload.request.CreateUserDTO;
import com.safra.sarasin.equiz.payload.request.LoginRequestDTO;
import com.safra.sarasin.equiz.payload.response.ApiResponse;
import com.safra.sarasin.equiz.payload.response.LoginResponse;
import com.safra.sarasin.equiz.services.UserServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserServiceImpl userService;

    @Tag(name = "EQuiz User APIs", description = "APIs for managing Quiz Users")
    @Operation(summary = "Create User", description = "API to create new User")
    @PostMapping("/account/create")
    public ResponseEntity<ApiResponse> userSignup(@Valid @RequestBody CreateUserDTO createUserDTO) {
        ApiResponse response = userService.createUser(createUserDTO);
        return new ResponseEntity<>(response, response.getHttpStatus());
    }

    @Tag(name = "EQuiz User APIs", description = "APIs for managing Quiz Users")
    @Operation(summary = "User Login", description = "API for User Login")
    @PostMapping("/account/signin")
    public ResponseEntity<LoginResponse> userSignIn(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        LoginResponse loginResponse = userService.signInAndValidateUser(loginRequestDTO);
        return new ResponseEntity<>(loginResponse, HttpStatus.OK);

    }


}
