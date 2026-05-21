package com.portfolio.portfolio_backend.service;

import org.springframework.stereotype.Service;

import com.portfolio.portfolio_backend.dto.request.LoginRequest;
import com.portfolio.portfolio_backend.dto.response.AuthResponse;
import com.portfolio.portfolio_backend.repository.AdminRepository;
import com.portfolio.portfolio_backend.security.JwtTokenProvider;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final AdminRepository adminRepository;

    public AuthResponse login(LoginRequest request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()));

        String token = tokenProvider.generateToken(auth.getName());
        var admin = adminRepository.findByUsername(auth.getName()).orElseThrow();

        return AuthResponse.builder()
                .token(token)
                .username(admin.getUsername())
                .email(admin.getEmail())
                .build();
    }
}
