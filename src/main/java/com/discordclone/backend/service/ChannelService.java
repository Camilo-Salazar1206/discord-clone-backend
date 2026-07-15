package com.discordclone.backend.service;

import com.discordclone.backend.entity.Channel;
import com.discordclone.backend.entity.ChannelType;
import com.discordclone.backend.entity.Server;
import com.discordclone.backend.entity.User;
import com.discordclone.backend.exception.ForbiddenException;
import com.discordclone.backend.exception.ResourceNotFoundException;
import com.discordclone.backend.repository.ChannelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChannelService {

    private final ChannelRepository channelRepository;
    private final ServerService serverService;

    public ChannelService(ChannelRepository channelRepository, ServerService serverService) {
        this.channelRepository = channelRepository;
        this.serverService = serverService;
    }

    public Channel create(Long serverId, String name, ChannelType type, User requester) {
        Server server = serverService.findById(serverId);
        requireMembership(serverId, requester);

        Channel channel = new Channel();
        channel.setName(name);
        channel.setType(type != null ? type : ChannelType.TEXT);
        channel.setServer(server);
        return channelRepository.save(channel);
    }

    public List<Channel> findByServer(Long serverId, User requester) {
        requireMembership(serverId, requester);
        return channelRepository.findByServerIdOrderByCreatedAtAsc(serverId);
    }

    public Channel findById(Long channelId) {
        return channelRepository.findById(channelId)
                .orElseThrow(() -> new ResourceNotFoundException("Canal no encontrado: " + channelId));
    }

    public Channel findByIdForMember(Long channelId, User requester) {
        Channel channel = findById(channelId);
        requireMembership(channel.getServer().getId(), requester);
        return channel;
    }

    private void requireMembership(Long serverId, User user) {
        if (!serverService.isMember(serverId, user.getId())) {
            throw new ForbiddenException("No perteneces a este servidor");
        }
    }
}
