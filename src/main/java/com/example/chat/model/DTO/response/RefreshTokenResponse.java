package com.example.chat.model.DTO.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record RefreshTokenResponse(
        UUID refreshTokenUuid,
        UUID userUuid,
        String token,
        LocalDateTime expiresAt
) {}
