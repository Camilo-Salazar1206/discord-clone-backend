package com.discordclone.backend.controller;

import com.discordclone.backend.dto.server.CreateServerRequest;
import com.discordclone.backend.dto.server.JoinServerRequest;
import com.discordclone.backend.dto.server.ServerResponse;
import com.discordclone.backend.entity.User;
import com.discordclone.backend.security.CurrentUser;
import com.discordclone.backend.service.ServerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servers")
public class ServerController {

    private final ServerService serverService;
    private final CurrentUser currentUser;

    public ServerController(ServerService serverService, CurrentUser currentUser) {
        this.serverService = serverService;
        this.currentUser = currentUser;
    }

    @PostMapping
    public ResponseEntity<ServerResponse> create(@Valid @RequestBody CreateServerRequest request) {
        User user = currentUser.get();
        var server = serverService.create(request.getName(), user);
        return ResponseEntity.status(HttpStatus.CREATED).body(ServerResponse.from(server));
    }

    @PostMapping("/join")
    public ResponseEntity<ServerResponse> join(@Valid @RequestBody JoinServerRequest request) {
        User user = currentUser.get();
        var server = serverService.joinByInviteCode(request.getInviteCode(), user);
        return ResponseEntity.ok(ServerResponse.from(server));
    }

    @GetMapping
    public List<ServerResponse> myServers() {
        User user = currentUser.get();
        return serverService.findMyServers(user).stream().map(ServerResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ServerResponse getById(@PathVariable Long id) {
        return ServerResponse.from(serverService.findById(id));
    }
}
