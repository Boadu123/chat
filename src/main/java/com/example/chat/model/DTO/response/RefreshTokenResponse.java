package com.example.chat.model.DTO.response;

public record RefreshTokenResponse(
        String accessToken,
        String refreshToken
) {}
