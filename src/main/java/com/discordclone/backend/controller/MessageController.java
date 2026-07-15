package com.discordclone.backend.controller;

import com.discordclone.backend.dto.message.MessageResponse;
import com.discordclone.backend.dto.message.SendMessageRequest;
import com.discordclone.backend.entity.User;
import com.discordclone.backend.security.CurrentUser;
import com.discordclone.backend.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

// Endpoint REST clásico: sirve para historial (paginado) y para mandar un mensaje
// desde un cliente que no tenga websocket disponible. Además de guardar el mensaje,
// lo publica por el broker de STOMP para que quienes estén conectados por
// websocket a este canal lo vean llegar en vivo, igual que si lo hubieran mandado por ahí.
@RestController
@RequestMapping("/api/channels/{channelId}/messages")
public class MessageController {

    private final MessageService messageService;
    private final CurrentUser currentUser;
    private final SimpMessagingTemplate messagingTemplate;

    public MessageController(MessageService messageService, CurrentUser currentUser, SimpMessagingTemplate messagingTemplate) {
        this.messageService = messageService;
        this.currentUser = currentUser;
        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping
    public ResponseEntity<MessageResponse> send(
            @PathVariable Long channelId,
            @Valid @RequestBody SendMessageRequest request
    ) {
        User user = currentUser.get();
        var message = messageService.send(channelId, request.getContent(), user);
        MessageResponse response = MessageResponse.from(message);

        messagingTemplate.convertAndSend("/topic/channels/" + channelId, response);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public Page<MessageResponse> history(
            @PathVariable Long channelId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size
    ) {
        User user = currentUser.get();
        Pageable pageable = PageRequest.of(page, size);
        return messageService.history(channelId, user, pageable).map(MessageResponse::from);
    }
}
