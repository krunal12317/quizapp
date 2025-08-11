package com.safra.sarasin.equiz.services.interfaces;

import com.safra.sarasin.equiz.entities.Users;
import com.safra.sarasin.equiz.payload.request.CreateUserDTO;
import com.safra.sarasin.equiz.payload.request.LoginRequestDTO;
import com.safra.sarasin.equiz.payload.response.ApiResponse;
import com.safra.sarasin.equiz.payload.response.LoginResponse;

public interface UserService {
    ApiResponse createUser(CreateUserDTO createUserDTO);

    LoginResponse signInAndValidateUser(LoginRequestDTO loginRequestDTO);

}
