package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.UserDto;
import com.korean.learningapp.payload.requests.LoginRequest;
import com.korean.learningapp.payload.requests.SignUpRequest;
import com.korean.learningapp.payload.responses.LoginResponse;
import com.korean.learningapp.services.AuthService;
import com.korean.learningapp.utils.CustomResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse response = authService.login(loginRequest);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @PostMapping("/auth/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody SignUpRequest signUpRequest) {
        String response = authService.signup(signUpRequest);

        return CustomResponse.success(HttpStatus.OK, response);
    }

    @GetMapping("/auth/me")
    public ResponseEntity<?> getLoggedInUser() {
        UserDto loggedInUser = authService.getLoggedInUser();

        return CustomResponse.success(HttpStatus.OK, loggedInUser);
    }
}
