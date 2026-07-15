package com.discordclone.backend.dto.auth;

// Lo que recibe el cliente después de un login o registro exitoso:
// el token que debe mandar en el header "Authorization: Bearer <token>" de ahí en adelante.
public class AuthResponse {

    private final String token;
    private final Long userId;
    private final String username;

    public AuthResponse(String token, Long userId, String username) {
        this.token = token;
        this.userId = userId;
        this.username = username;
    }

    public String getToken() {
        return token;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }
}
