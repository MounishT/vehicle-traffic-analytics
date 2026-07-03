package com.vta.service.interfaces;

import com.vta.dto.request.ChangePasswordRequest;
import com.vta.dto.request.ForgotPasswordRequest;
import com.vta.dto.request.LoginRequest;
import com.vta.dto.request.RefreshTokenRequest;
import com.vta.dto.request.RegisterRequest;
import com.vta.dto.request.ResetPasswordRequest;
import com.vta.dto.response.AuthResponse;
import com.vta.dto.response.UserResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {
    AuthResponse login(LoginRequest request, HttpServletRequest httpRequest);
    AuthResponse register(RegisterRequest request);
    AuthResponse refreshToken(RefreshTokenRequest request);
    void logout(Long userId, String refreshToken);
    void forgotPassword(ForgotPasswordRequest request);
    void resetPassword(ResetPasswordRequest request);
    void changePassword(Long userId, ChangePasswordRequest request);
    UserResponse getCurrentUser(Long userId);
    void validateResetToken(String token);
}
