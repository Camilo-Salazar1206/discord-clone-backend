package com.discordclone.backend.dto.channel;

import com.discordclone.backend.entity.Channel;
import com.discordclone.backend.entity.ChannelType;

public class ChannelResponse {

    private final Long id;
    private final String name;
    private final ChannelType type;
    private final Long serverId;

    public ChannelResponse(Long id, String name, ChannelType type, Long serverId) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.serverId = serverId;
    }

    public static ChannelResponse from(Channel channel) {
        return new ChannelResponse(
                channel.getId(),
                channel.getName(),
                channel.getType(),
                channel.getServer().getId()
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ChannelType getType() {
        return type;
    }

    public Long getServerId() {
        return serverId;
    }
}
