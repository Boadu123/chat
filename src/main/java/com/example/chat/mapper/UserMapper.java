package com.example.chat.mapper;

import com.example.chat.model.DTO.request.CreateUserRequestDTO;
import com.example.chat.model.DTO.response.UserResponse;
import com.example.chat.model.entities.User;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserMapper {

    public static User toEntity(CreateUserRequestDTO request) {
        return User.builder()
                .userUuid(UUID.randomUUID())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .passwordHash(request.password())
                .build();
    }

    public static UserResponse toResponse(User entity) {
        return new UserResponse(
                entity.getUserUuid(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getCreatedAt()
        );
    }
}
