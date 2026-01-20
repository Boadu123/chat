package com.example.chat.model.DTO.response;

public record LoginResponseDTO(
        String accessToken,
        String refreshToken,
        UserResponse user
) {}
