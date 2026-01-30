package com.kash.ticketing.service.impl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.kash.ticketing.entity.RefreshToken;
import com.kash.ticketing.repository.RefreshTokenRepository;
import com.kash.ticketing.service.RefreshTokenService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private static final long REFRESH_TOKEN_EXPIRATION_MS = 7 * 24 * 60 * 60 * 1000; // 7 days  

    private final RefreshTokenRepository refreshTokenRepository;
    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }


    @Override
    public RefreshToken create(String userName) {
        //refreshTokenRepository.deleteByUserName(userName);
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUserName(userName);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiryDate(java.time.LocalDateTime.now().plusNanos(REFRESH_TOKEN_EXPIRATION_MS * 1_000_000));
        return refreshTokenRepository.save(refreshToken);   
    }

    @Override
    public RefreshToken validate(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
        if (refreshToken.getExpiryDate().isBefore(java.time.LocalDateTime.now())) {
            throw new RuntimeException("Refresh token has expired");
        }
        return refreshToken;
    }

    @Override
    public void deleteByUsername(String userName) {
        refreshTokenRepository.deleteByUserName(userName);
    }

}
