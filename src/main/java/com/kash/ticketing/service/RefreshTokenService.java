package com.kash.ticketing.service;

import com.kash.ticketing.entity.RefreshToken;


public interface RefreshTokenService {

    RefreshToken create(String userName);
    RefreshToken validate(String token);
    void deleteByUsername(String userName);
}
