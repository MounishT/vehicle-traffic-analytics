package com.vta.service.impl;

import com.vta.dto.request.ChangePasswordRequest;
import com.vta.dto.request.ForgotPasswordRequest;
import com.vta.dto.request.LoginRequest;
import com.vta.dto.request.RefreshTokenRequest;
import com.vta.dto.request.RegisterRequest;
import com.vta.dto.request.ResetPasswordRequest;
import com.vta.dto.response.AuthResponse;
import com.vta.dto.response.UserResponse;
import com.vta.entity.PasswordResetToken;
import com.vta.entity.RefreshToken;
import com.vta.entity.Role;
import com.vta.entity.User;
import com.vta.enums.RoleType;
import com.vta.exception.BadRequestException;
import com.vta.exception.DuplicateResourceException;
import com.vta.exception.ResourceNotFoundException;
import com.vta.exception.UnauthorizedException;
import com.vta.mapper.UserMapper;
import com.vta.repository.PasswordResetTokenRepository;
import com.vta.repository.RefreshTokenRepository;
import com.vta.repository.RoleRepository;
import com.vta.repository.UserRepository;
import com.vta.security.JwtTokenProvider;
import com.vta.security.UserPrincipal;
import com.vta.service.interfaces.AuditService;
import com.vta.service.interfaces.AuthService;
import com.vta.service.interfaces.EmailService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final JwtTokenProvider tokenProvider;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final EmailService emailService;
    private final AuditService auditService;

    @Value("${app.security.max-login-attempts}")
    private int maxLoginAttempts;

    @Value("${app.security.account-lock-duration-minutes}")
    private int lockDurationMinutes;

    @Override
    @Transactional
    public AuthResponse login(LoginRequest request, HttpServletRequest httpRequest) {
        User user = userRepository.findByUsernameOrEmail(request.getUsernameOrEmail(), request.getUsernameOrEmail())
            .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!user.getIsActive()) {
            throw new BadCredentialsException("Account is disabled");
        }

        if (user.getIsAccountLocked()) {
            throw new LockedException("Account is locked due to too many failed attempts");
        }

        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsernameOrEmail(), request.getPassword()));

            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();

            user.setFailedLoginAttempts(0);
            user.setLastLoginAt(LocalDateTime.now());
            user.setLastLoginIp(httpRequest.getRemoteAddr());
            userRepository.save(user);

            String accessToken = tokenProvider.generateAccessToken(user.getId(), user.getUsername());
            String refreshToken = tokenProvider.generateRefreshToken(user.getId());

            RefreshToken tokenEntity = RefreshToken.builder()
                .token(refreshToken)
                .user(user)
                .expiresAt(LocalDateTime.now().plusSeconds(tokenProvider.getExpirationMs() / 1000 * 7))
                .deviceInfo(httpRequest.getHeader("User-Agent"))
                .build();
            refreshTokenRepository.save(tokenEntity);

            auditService.log("LOGIN", "User", user.getId(), "User logged in", "SUCCESS");

            return buildAuthResponse(user, accessToken, refreshToken);

        } catch (BadCredentialsException e) {
            user.setFailedLoginAttempts(user.getFailedLoginAttempts() + 1);
            if (user.getFailedLoginAttempts() >= maxLoginAttempts) {
                user.setIsAccountLocked(true);
                auditService.log("ACCOUNT_LOCKED", "User", user.getId(), 
                    "Account locked after " + maxLoginAttempts + " failed attempts", "WARNING");
            }
            userRepository.save(user);
            throw e;
        }
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("User", "username", request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("User", "email", request.getEmail());
        }

        Role viewerRole = roleRepository.findByName(RoleType.VIEWER)
            .orElseThrow(() -> new ResourceNotFoundException("Role", "name", RoleType.VIEWER));

        User user = User.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .passwordHash(passwordEncoder.encode(request.getPassword()))
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .phone(request.getPhone())
            .isActive(true)
            .isAccountLocked(false)
            .failedLoginAttempts(0)
            .roles(new HashSet<>(Set.of(viewerRole)))
            .build();

        user = userRepository.save(user);

        String accessToken = tokenProvider.generateAccessToken(user.getId(), user.getUsername());
        String refreshToken = tokenProvider.generateRefreshToken(user.getId());

        auditService.log("REGISTER", "User", user.getId(), "User registered", "SUCCESS");

        return buildAuthResponse(user, accessToken, refreshToken);
    }

    @Override
    @Transactional
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        RefreshToken storedToken = refreshTokenRepository.findByToken(request.getRefreshToken())
            .orElseThrow(() -> new BadRequestException("Invalid refresh token"));

        if (storedToken.isExpired() || storedToken.getIsRevoked()) {
            refreshTokenRepository.delete(storedToken);
            throw new BadRequestException("Refresh token has expired or been revoked");
        }

        storedToken.setIsRevoked(true);
        refreshTokenRepository.save(storedToken);

        User user = storedToken.getUser();
        String newAccessToken = tokenProvider.generateAccessToken(user.getId(), user.getUsername());
        String newRefreshToken = tokenProvider.generateRefreshToken(user.getId());

        RefreshToken newTokenEntity = RefreshToken.builder()
            .token(newRefreshToken)
            .user(user)
            .expiresAt(LocalDateTime.now().plusDays(7))
            .build();
        refreshTokenRepository.save(newTokenEntity);

        return buildAuthResponse(user, newAccessToken, newRefreshToken);
    }

    @Override
    @Transactional
    public void logout(Long userId, String refreshToken) {
        if (refreshToken != null) {
            refreshTokenRepository.findByToken(refreshToken).ifPresent(token -> {
                token.setIsRevoked(true);
                refreshTokenRepository.save(token);
            });
        }
        refreshTokenRepository.deleteByUserId(userId);
        auditService.log("LOGOUT", "User", userId, "User logged out", "SUCCESS");
    }

    @Override
    @Transactional
    public void forgotPassword(ForgotPasswordRequest request) {
        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            String token = UUID.randomUUID().toString();
            PasswordResetToken resetToken = PasswordResetToken.builder()
                .token(token)
                .user(user)
                .expiresAt(LocalDateTime.now().plusHours(1))
                .build();
            passwordResetTokenRepository.save(resetToken);

            String resetUrl = "http://localhost:5173/reset-password?token=" + token;
            emailService.sendPasswordResetEmail(user.getEmail(), resetUrl);
            auditService.log("FORGOT_PASSWORD", "User", user.getId(), "Password reset requested", "SUCCESS");
        });
    }

    @Override
    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        PasswordResetToken resetToken = passwordResetTokenRepository.findByToken(request.getToken())
            .orElseThrow(() -> new BadRequestException("Invalid or expired reset token"));

        if (resetToken.isExpired() || resetToken.getIsUsed()) {
            throw new BadRequestException("Reset token has expired or already been used");
        }

        User user = resetToken.getUser();
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        resetToken.setIsUsed(true);
        passwordResetTokenRepository.save(resetToken);

        refreshTokenRepository.deleteByUserId(user.getId());

        auditService.log("RESET_PASSWORD", "User", user.getId(), "Password reset completed", "SUCCESS");
    }

    @Override
    @Transactional
    public void changePassword(Long userId, ChangePasswordRequest request) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) {
            throw new BadRequestException("Current password is incorrect");
        }

        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        refreshTokenRepository.deleteByUserId(userId);

        auditService.log("CHANGE_PASSWORD", "User", userId, "Password changed", "SUCCESS");
    }

    @Override
    public UserResponse getCurrentUser(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        return userMapper.toResponse(user);
    }

    @Override
    public void validateResetToken(String token) {
        PasswordResetToken resetToken = passwordResetTokenRepository.findByToken(token)
            .orElseThrow(() -> new BadRequestException("Invalid token"));
        if (resetToken.isExpired() || resetToken.getIsUsed()) {
            throw new BadRequestException("Token has expired or already been used");
        }
    }

    private AuthResponse buildAuthResponse(User user, String accessToken, String refreshToken) {
        return AuthResponse.builder()
            .id(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .firstName(user.getFirstName())
            .lastName(user.getLastName())
            .accessToken(accessToken)
            .refreshToken(refreshToken)
            .tokenType("Bearer")
            .expiresIn(tokenProvider.getExpirationMs())
            .roles(user.getRoles().stream().map(r -> r.getName().name()).collect(Collectors.toSet()))
            .permissions(user.getRoles().stream()
                .flatMap(r -> r.getPermissions().stream())
                .map(p -> p.getName().name())
                .collect(Collectors.toSet()))
            .build();
    }
}
