package com.discordclone.backend.security;

import com.discordclone.backend.entity.User;
import com.discordclone.backend.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

// Atajo para que los controllers obtengan el User (entidad JPA completa) que está
// autenticado en la petición actual, sin repetir la lógica de leer el SecurityContext
// y buscarlo en la base de datos cada vez.
@Component
public class CurrentUser {

    private final UserRepository userRepository;

    public CurrentUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User get() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new IllegalStateException("Usuario autenticado no encontrado en la base de datos"));
    }
}
