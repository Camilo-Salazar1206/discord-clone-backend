package com.discordclone.backend.exception;

// Se lanza cuando se busca algo por id (servidor, canal, mensaje...) y no existe.
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
