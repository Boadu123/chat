package com.example.chat.service.Interface;

import com.example.chat.model.DTO.request.*;
import com.example.chat.model.DTO.response.UserResponse;
import java.util.UUID;

public interface IUserService {
    UserResponse getUserProfile(UUID userId);
    UserResponse updateProfile(UUID userId, UpdateUserRequestDTO request);
    void changePassword(UUID userId, ChangePasswordRequestDTO request);
    void changeEmail(UUID userId, ChangeEmailRequestDTO request);
}
