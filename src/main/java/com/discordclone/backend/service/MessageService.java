package com.discordclone.backend.service;

import com.discordclone.backend.entity.Channel;
import com.discordclone.backend.entity.Message;
import com.discordclone.backend.entity.User;
import com.discordclone.backend.repository.MessageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final ChannelService channelService;

    public MessageService(MessageRepository messageRepository, ChannelService channelService) {
        this.messageRepository = messageRepository;
        this.channelService = channelService;
    }

    public Message send(Long channelId, String content, User author) {
        // findByIdForMember ya valida que el autor pertenezca al servidor del canal.
        Channel channel = channelService.findByIdForMember(channelId, author);

        Message message = new Message();
        message.setChannel(channel);
        message.setAuthor(author);
        message.setContent(content);
        return messageRepository.save(message);
    }

    public Page<Message> history(Long channelId, User requester, Pageable pageable) {
        channelService.findByIdForMember(channelId, requester);
        return messageRepository.findByChannelIdOrderByCreatedAtDesc(channelId, pageable);
    }
}
