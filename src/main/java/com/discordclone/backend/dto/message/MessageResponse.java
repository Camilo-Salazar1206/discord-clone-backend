package com.discordclone.backend.dto.message;

import com.discordclone.backend.entity.Message;

import java.time.Instant;

public class MessageResponse {

    private final Long id;
    private final String content;
    private final Long channelId;
    private final Long authorId;
    private final String authorUsername;
    private final Instant createdAt;

    public MessageResponse(Long id, String content, Long channelId, Long authorId, String authorUsername, Instant createdAt) {
        this.id = id;
        this.content = content;
        this.channelId = channelId;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
        this.createdAt = createdAt;
    }

    public static MessageResponse from(Message message) {
        return new MessageResponse(
                message.getId(),
                message.getContent(),
                message.getChannel().getId(),
                message.getAuthor().getId(),
                message.getAuthor().getUsername(),
                message.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public Long getChannelId() {
        return channelId;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getAuthorUsername() {
        return authorUsername;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
