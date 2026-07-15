package com.discordclone.backend.controller;

import com.discordclone.backend.dto.channel.ChannelResponse;
import com.discordclone.backend.dto.channel.CreateChannelRequest;
import com.discordclone.backend.entity.User;
import com.discordclone.backend.security.CurrentUser;
import com.discordclone.backend.service.ChannelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers/{serverId}/channels")
public class ChannelController {

    private final ChannelService channelService;
    private final CurrentUser currentUser;

    public ChannelController(ChannelService channelService, CurrentUser currentUser) {
        this.channelService = channelService;
        this.currentUser = currentUser;
    }

    @PostMapping
    public ResponseEntity<ChannelResponse> create(
            @PathVariable Long serverId,
            @Valid @RequestBody CreateChannelRequest request
    ) {
        User user = currentUser.get();
        var channel = channelService.create(serverId, request.getName(), request.getType(), user);
        return ResponseEntity.status(HttpStatus.CREATED).body(ChannelResponse.from(channel));
    }

    @GetMapping
    public List<ChannelResponse> list(@PathVariable Long serverId) {
        User user = currentUser.get();
        return channelService.findByServer(serverId, user).stream().map(ChannelResponse::from).toList();
    }
}
