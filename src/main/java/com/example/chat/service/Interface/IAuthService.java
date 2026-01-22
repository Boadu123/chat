package com.example.chat.service.Interface;

import com.example.chat.model.DTO.request.CreateRefreshTokenRequest;
import com.example.chat.model.DTO.request.CreateUserRequestDTO;
import com.example.chat.model.DTO.request.LoginRequestDTO;
import com.example.chat.model.DTO.response.LoginResponseDTO;
import com.example.chat.model.DTO.response.RefreshTokenResponse;
import com.example.chat.model.DTO.response.UserResponse;

public interface IAuthService {
    UserResponse register(CreateUserRequestDTO request);
    LoginResponseDTO login(LoginRequestDTO request);
    RefreshTokenResponse refreshToken(CreateRefreshTokenRequest request);
    void logout(String email);
    void resetPassword(String email, String otp, String newPassword);
    void forgotPassword(String email);
}
