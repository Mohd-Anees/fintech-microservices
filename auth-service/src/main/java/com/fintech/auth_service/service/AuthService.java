package com.fintech.auth_service.service;

import com.fintech.auth_service.dto.AuditEvent;
import com.fintech.auth_service.dto.LoginRequest;
import com.fintech.auth_service.dto.LoginResponse;
import com.fintech.auth_service.dto.RegisterRequest;
import com.fintech.auth_service.entities.User;
import com.fintech.auth_service.kafka.AuditEventProducer;
import com.fintech.auth_service.repository.UserRepository;
import com.fintech.auth_service.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuditEventProducer auditEventProducer;

    public String register(RegisterRequest request) {

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);

        auditEventProducer.sendAuditEvent(AuditEvent.builder()
                .username(request.getUsername())
                .action("REGISTER")
                .service("auth-service")
                .status("SUCCESS")
                .details("New user registered")
                .build());

        return "User registered successfully";
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> {
                    auditEventProducer.sendAuditEvent(AuditEvent.builder()
                            .username(request.getUsername())
                            .action("LOGIN")
                            .service("auth-service")
                            .status("FAILED")
                            .details("User not found")
                            .build());
                    return new RuntimeException("User not found");
                });

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            auditEventProducer.sendAuditEvent(AuditEvent.builder()
                    .username(request.getUsername())
                    .action("LOGIN")
                    .service("auth-service")
                    .status("FAILED")
                    .details("Invalid password")
                    .build());
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        auditEventProducer.sendAuditEvent(AuditEvent.builder()
                .username(user.getUsername())
                .action("LOGIN")
                .service("auth-service")
                .status("SUCCESS")
                .details("User logged in successfully")
                .build());

        return new LoginResponse(token, user.getUsername(), user.getRole());
    }
}