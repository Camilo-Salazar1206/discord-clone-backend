package com.discordclone.backend.dto.server;

import jakarta.validation.constraints.NotBlank;

public class JoinServerRequest {

    @NotBlank
    private String inviteCode;

    public String getInviteCode() {
        return inviteCode;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }
}
