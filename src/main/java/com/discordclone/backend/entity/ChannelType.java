package com.discordclone.backend.entity;

// De momento el proyecto solo implementa chat de texto; VOICE queda declarado
// para cuando se agregue soporte de audio, sin tener que migrar la tabla otra vez.
public enum ChannelType {
    TEXT,
    VOICE
}
