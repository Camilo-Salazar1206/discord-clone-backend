package com.discordclone.backend.dto.server;

import com.discordclone.backend.entity.Server;

public class ServerResponse {

    private final Long id;
    private final String name;
    private final String inviteCode;
    private final Long ownerId;

    public ServerResponse(Long id, String name, String inviteCode, Long ownerId) {
        this.id = id;
        this.name = name;
        this.inviteCode = inviteCode;
        this.ownerId = ownerId;
    }

    public static ServerResponse from(Server server) {
        return new ServerResponse(
                server.getId(),
                server.getName(),
                server.getInviteCode(),
                server.getOwner().getId()
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public Long getOwnerId() {
        return ownerId;
    }
}
