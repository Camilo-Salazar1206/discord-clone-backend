package com.discordclone.backend.controller;

import com.discordclone.backend.dto.auth.AuthResponse;
import com.discordclone.backend.dto.auth.LoginRequest;
import com.discordclone.backend.dto.auth.RegisterRequest;
import com.discordclone.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Únicos endpoints públicos junto con /api/health: no requieren token porque
// son justamente los que sirven para conseguir uno.
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
