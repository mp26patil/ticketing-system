package com.kash.ticketing.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kash.ticketing.dto.RegisterRequestDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/registration")
public class RegistrationController {
    private final com.kash.ticketing.service.AuthService authService;
    public RegistrationController(com.kash.ticketing.service.AuthService authService) {
        this.authService = authService;
    }

    @PostMapping
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegisterRequestDto registerRequestDto) {
        authService.registerUser(registerRequestDto.getUsername(), registerRequestDto.getPassword());
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }
}
