package com.example.chat.mapper;

import com.example.chat.model.DTO.request.CreateAccessTokenRequest;
import com.example.chat.model.DTO.response.AccessTokenResponse;
import com.example.chat.model.entities.AccessToken;
import com.example.chat.model.entities.User;

import java.util.UUID;

public class AccessTokenMapper {

    public static AccessToken toEntity(CreateAccessTokenRequest request, User user) {
        return AccessToken.builder()
                .accessTokenId(UUID.randomUUID())
                .user(user)
                .token(request.token())
                .expiresAt(request.expiresAt())
                .build();
    }

    public static AccessTokenResponse toResponse(AccessToken entity) {
        return new AccessTokenResponse(
                entity.getAccessTokenId(),
                entity.getUser().getUserUuid(),
                entity.getToken(),
                entity.getExpiresAt()
        );
    }
}
