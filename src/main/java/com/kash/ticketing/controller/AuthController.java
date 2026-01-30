package com.kash.ticketing.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kash.ticketing.dto.AuthResponseDto;
import com.kash.ticketing.dto.LoginRequestDto;
import com.kash.ticketing.dto.RegisterRequestDto;
import com.kash.ticketing.entity.RefreshToken;
import com.kash.ticketing.security.JwtUtil;
import com.kash.ticketing.security.UserDetailsServiceImpl;
import com.kash.ticketing.service.RefreshTokenService;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserDetailsServiceImpl userDetailsServiceImpl;
    private final RefreshTokenService refreshTokenService;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil,UserDetailsServiceImpl userDetailsServiceImpl, RefreshTokenService refreshTokenService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsServiceImpl = userDetailsServiceImpl;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody LoginRequestDto authRequest) {
        UsernamePasswordAuthenticationToken authToken =new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword());
        authenticationManager.authenticate(authToken);
        final UserDetails userDetails =userDetailsServiceImpl.loadUserByUsername(authRequest.getUsername());
        String token = jwtUtil.generateToken(userDetails);
        System.out.println("username------------>"+authRequest.getUsername());
        String refreshToken = refreshTokenService.create(authRequest.getUsername()).getToken();
        return new AuthResponseDto(token, refreshToken);
    }

    @PostMapping("/refresh")
    public AuthResponseDto refresh(@RequestBody String refreshToken) {
        RefreshToken validatedToken = refreshTokenService.validate(refreshToken);
        UserDetails userDetails = userDetailsServiceImpl.loadUserByUsername(validatedToken.getUserName());
        String newToken = jwtUtil.generateToken(userDetails);
        return new AuthResponseDto(newToken, refreshToken);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestBody String refreshToken) {
        RefreshToken validatedToken = refreshTokenService.validate(refreshToken);
        refreshTokenService.deleteByUsername(validatedToken.getUserName());
        return ResponseEntity.ok("Logged out successfully");
    }
}
