package com.example.chat.repository;

import com.example.chat.model.entities.PasswordResetToken;
import com.example.chat.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, UUID> {
    Optional<PasswordResetToken> findByOtpAndUser(String otp, User user);
    Optional<PasswordResetToken> findByUser(User user);
    void deleteByUser(User user);
}
