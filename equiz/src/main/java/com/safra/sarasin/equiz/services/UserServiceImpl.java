package com.safra.sarasin.equiz.services;

import com.safra.sarasin.equiz.entities.Users;
import com.safra.sarasin.equiz.exceptions.ApiException;
import com.safra.sarasin.equiz.payload.request.CreateUserDTO;
import com.safra.sarasin.equiz.payload.request.LoginRequestDTO;
import com.safra.sarasin.equiz.payload.response.ApiResponse;
import com.safra.sarasin.equiz.payload.response.LoginResponse;
import com.safra.sarasin.equiz.repositories.UserRepository;
import com.safra.sarasin.equiz.services.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final ModelMapper modelMapper;

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse createUser(CreateUserDTO createUserDTO) {
        Optional<Users> user = userRepository.findByEmail(createUserDTO.getEmail());
        if(user.isPresent()){
            throw new ApiException("A user with this email already exists!");
        }
        Users createUser = modelMapper.map(createUserDTO, Users.class);
        createUser.setPassword(passwordEncoder.encode(createUserDTO.getPassword()));
        createUser.setRole("USER");
       Users userSaved = userRepository.save(createUser);
        ApiResponse apiResponse = new ApiResponse();
        if(ObjectUtils.isEmpty(userSaved)){
            apiResponse.setMessage("Failure");
            apiResponse.setHttpStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        } else {
            apiResponse.setMessage("Success");
            apiResponse.setHttpStatus(HttpStatus.OK);
        }
        return apiResponse;
    }

    @Override
    public LoginResponse signInAndValidateUser(LoginRequestDTO loginRequestDTO) {
        Users user =
        userRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid username or password");
        }
        return new LoginResponse(
                true,
                "Login successful",
                user.getUserName(),
                Arrays.asList(user.getRole())
        );
    }




}
