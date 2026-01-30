package com.kash.ticketing.service;

import org.springframework.stereotype.Service;

import com.kash.ticketing.entity.enums.Role;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AuthService {
    private final com.kash.ticketing.repository.UserRepository userRepository;
    private final org.springframework.security.crypto.password.PasswordEncoder passwordEncoder; 

    public AuthService(com.kash.ticketing.repository.UserRepository userRepository, org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerUser(String username, String password) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        com.kash.ticketing.entity.User user = new com.kash.ticketing.entity.User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.ROLE_USER);

        userRepository.save(user);
    }


}
