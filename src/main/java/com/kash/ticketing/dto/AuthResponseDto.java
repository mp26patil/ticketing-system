package com.kash.ticketing.dto;

public class AuthResponseDto {

    private String token;
    private String refreshToken;    

    public AuthResponseDto(String token, String refreshToken) {
        this.token = token;
        this.refreshToken = refreshToken;
    }
    
    public String getToken() {
        return token;
    }

    public String getRefreshToken() {
        return refreshToken;
    }
}