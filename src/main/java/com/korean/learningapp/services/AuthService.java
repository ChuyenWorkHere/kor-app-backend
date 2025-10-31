package com.korean.learningapp.services;

import com.korean.learningapp.payload.UserDto;
import com.korean.learningapp.payload.requests.LoginRequest;
import com.korean.learningapp.payload.requests.SignUpRequest;
import com.korean.learningapp.payload.responses.LoginResponse;
import jakarta.validation.Valid;

public interface AuthService {
    LoginResponse login(LoginRequest request);

    String signup(SignUpRequest signUpRequest);

    UserDto getLoggedInUser();
}
