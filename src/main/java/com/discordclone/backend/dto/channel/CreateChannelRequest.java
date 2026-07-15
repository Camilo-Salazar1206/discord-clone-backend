package com.discordclone.backend.dto.channel;

import com.discordclone.backend.entity.ChannelType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateChannelRequest {

    @NotBlank
    @Size(min = 1, max = 64)
    private String name;

    // Opcional: si no se manda, el servicio lo crea como TEXT por defecto.
    private ChannelType type;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ChannelType getType() {
        return type;
    }

    public void setType(ChannelType type) {
        this.type = type;
    }
}
