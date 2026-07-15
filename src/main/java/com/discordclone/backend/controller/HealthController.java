package com.discordclone.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

// @RestController le dice a Spring: "esta clase expone endpoints HTTP".
// Cada método marcado con @GetMapping responde a una petición GET.
@RestController
public class HealthController {

    // Al entrar a http://localhost:8080/api/health en el navegador,
    // este método se ejecuta y devuelve un JSON.
    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "ok", "mensaje", "El backend del discord-clone está vivo");
    }

}
