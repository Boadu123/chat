package com.example.chat.service;

import com.example.chat.exceptions.EmailAlreadyExistsException;
import com.example.chat.mapper.RefreshTokenMapper;
import com.example.chat.mapper.UserMapper;
import com.example.chat.model.DTO.request.CreateRefreshTokenRequest;
import com.example.chat.model.DTO.request.CreateUserRequestDTO;
import com.example.chat.model.DTO.request.LoginRequestDTO;
import com.example.chat.model.DTO.response.LoginResponseDTO;
import com.example.chat.model.DTO.response.RefreshTokenResponse;
import com.example.chat.model.DTO.response.UserResponse;
import com.example.chat.model.entities.PasswordResetToken;
import com.example.chat.model.entities.RefreshToken;
import com.example.chat.model.entities.User;
import com.example.chat.repository.PasswordResetTokenRepository;
import com.example.chat.repository.UserRepository;
import com.example.chat.security.JwtUtil;
import com.example.chat.service.Interface.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthService implements IAuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final EmailService emailService;

    @Override
    @Transactional
    public UserResponse register(CreateUserRequestDTO request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        System.out.println("Does user exist");
        User user = User.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .build();
        System.out.println("Does user exist" + user);


        User savedUser = userRepository.save(user);
        return UserMapper.toResponse(savedUser);
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String accessToken = jwtUtil.generateAccessToken(user);
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getEmail());

        RefreshTokenResponse refreshTokenResponse = RefreshTokenMapper.toResponse(accessToken, refreshToken);

        return new LoginResponseDTO(
                refreshTokenResponse.accessToken(),
                refreshTokenResponse.refreshToken(),
                UserMapper.toResponse(user)
        );
    }

    @Override
    public RefreshTokenResponse refreshToken(CreateRefreshTokenRequest request) {
        RefreshToken refreshToken = refreshTokenService.findByToken(request.token())
                .map(refreshTokenService::verifyExpiration)
                .orElseThrow(() -> new RuntimeException("Refresh token is not in database!"));

        User user = refreshToken.getUser();
        String newAccessToken = jwtUtil.generateAccessToken(user);

        return RefreshTokenMapper.toResponse(newAccessToken, refreshToken);
    }

    @Override
    @Transactional
    public void logout(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        refreshTokenService.deleteByUserId(user.getUserUuid());
    }

    @Transactional
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        passwordResetTokenRepository.findByUser(user)
                .ifPresent(passwordResetTokenRepository::delete);

        String otp = String.format("%06d", new Random().nextInt(999999));

        PasswordResetToken token = PasswordResetToken.builder()
                .user(user)
                .otp(otp)
                .expiryDate(LocalDateTime.now().plusMinutes(15))
                .build();
        passwordResetTokenRepository.save(token);

        emailService.sendSimpleEmail(user.getEmail(), "Your reset password is below" ,otp);
    }

    @Transactional
    public void resetPassword(String email, String otp, String newPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        PasswordResetToken resetToken = passwordResetTokenRepository.findByOtpAndUser(otp, user)
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));

        if (resetToken.isExpired()) {
            passwordResetTokenRepository.delete(resetToken);
            throw new RuntimeException("OTP has expired. Please request a new one.");
        }

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        passwordResetTokenRepository.delete(resetToken);
    }
}