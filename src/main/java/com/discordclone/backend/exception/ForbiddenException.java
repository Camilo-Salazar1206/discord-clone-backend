package com.discordclone.backend.exception;

// Se lanza cuando el usuario está autenticado pero no tiene permiso para hacer
// la acción (ej: mandar un mensaje en un canal de un servidor al que no pertenece).
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}
