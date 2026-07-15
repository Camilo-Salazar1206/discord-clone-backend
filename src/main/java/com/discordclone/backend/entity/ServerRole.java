package com.discordclone.backend.entity;

// Rol que tiene un usuario dentro de un servidor específico.
// OWNER: creó el servidor. ADMIN: puede gestionar canales y miembros. MEMBER: uso normal.
public enum ServerRole {
    OWNER,
    ADMIN,
    MEMBER
}
