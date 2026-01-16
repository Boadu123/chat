package com.example.chat.mapper;

import com.example.chat.model.DTO.request.CreateRefreshTokenRequest;
import com.example.chat.model.DTO.response.RefreshTokenResponse;
import com.example.chat.model.entities.RefreshToken;
import com.example.chat.model.entities.User;

import java.util.UUID;

public class RefreshTokenMapper {

    public static RefreshToken toEntity(CreateRefreshTokenRequest request, User user) {
        return RefreshToken.builder()
                .refreshTokenUuid(UUID.randomUUID())
                .user(user)
                .token(request.token())
                .expiresAt(request.expiresAt())
                .build();
    }

    public static RefreshTokenResponse toResponse(RefreshToken entity) {
        return new RefreshTokenResponse(
                entity.getRefreshTokenUuid(),
                entity.getUser().getUserUuid(),
                entity.getToken(),
                entity.getExpiresAt()
        );
    }
}
