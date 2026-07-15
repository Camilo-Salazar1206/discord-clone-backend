package com.discordclone.backend.service;

import com.discordclone.backend.entity.Server;
import com.discordclone.backend.entity.ServerMember;
import com.discordclone.backend.entity.ServerRole;
import com.discordclone.backend.entity.User;
import com.discordclone.backend.exception.BadRequestException;
import com.discordclone.backend.exception.ResourceNotFoundException;
import com.discordclone.backend.repository.ServerMemberRepository;
import com.discordclone.backend.repository.ServerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ServerService {

    private final ServerRepository serverRepository;
    private final ServerMemberRepository serverMemberRepository;

    public ServerService(ServerRepository serverRepository, ServerMemberRepository serverMemberRepository) {
        this.serverRepository = serverRepository;
        this.serverMemberRepository = serverMemberRepository;
    }

    @Transactional
    public Server create(String name, User owner) {
        Server server = new Server();
        server.setName(name);
        server.setOwner(owner);
        serverRepository.save(server);

        ServerMember membership = new ServerMember();
        membership.setServer(server);
        membership.setUser(owner);
        membership.setRole(ServerRole.OWNER);
        serverMemberRepository.save(membership);

        return server;
    }

    @Transactional
    public Server joinByInviteCode(String inviteCode, User user) {
        Server server = serverRepository.findByInviteCode(inviteCode)
                .orElseThrow(() -> new ResourceNotFoundException("Código de invitación inválido"));

        if (serverMemberRepository.existsByServerIdAndUserId(server.getId(), user.getId())) {
            throw new BadRequestException("Ya eres miembro de este servidor");
        }

        ServerMember membership = new ServerMember();
        membership.setServer(server);
        membership.setUser(user);
        membership.setRole(ServerRole.MEMBER);
        serverMemberRepository.save(membership);

        return server;
    }

    public List<Server> findMyServers(User user) {
        return serverMemberRepository.findByUserId(user.getId()).stream()
                .map(ServerMember::getServer)
                .toList();
    }

    public Server findById(Long id) {
        return serverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servidor no encontrado: " + id));
    }

    // Lanza ForbiddenException indirectamente vía el caller si no es miembro;
    // este método solo responde la pregunta de pertenencia.
    public boolean isMember(Long serverId, Long userId) {
        return serverMemberRepository.existsByServerIdAndUserId(serverId, userId);
    }
}
