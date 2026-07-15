package com.discordclone.backend.exception;

// Se lanza cuando la petición está bien formada pero el dato en sí no tiene sentido
// (ej: email ya registrado, código de invitación inválido).
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
