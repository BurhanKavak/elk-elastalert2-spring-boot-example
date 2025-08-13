package com.burhan.anomalyorderapp.controller;

import com.burhan.anomalyorderapp.domain.dto.request.LoginRequest;
import com.burhan.anomalyorderapp.domain.dto.request.RegisterRequest;
import com.burhan.anomalyorderapp.service.user.port.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication management APIs")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(
            summary = "Register a new user",
            description = "Register a new user with username, password and email"
    )
    @ApiResponse(
            responseCode = "200",
            description = "User successfully registered"
    )
    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Login user",
            description = "Authenticate user with username and password"
    )
    @ApiResponse(
            responseCode = "200",
            description = "User successfully authenticated"
    )
    @ApiResponse(
            responseCode = "401",
            description = "Invalid credentials or account locked"
    )
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        String response = authService.login(request);
        return ResponseEntity.ok(response);
    }
} 