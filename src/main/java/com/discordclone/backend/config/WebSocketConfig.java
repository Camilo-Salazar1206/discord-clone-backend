package com.discordclone.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

// Configura el chat en tiempo real usando STOMP sobre WebSocket:
// - El cliente se conecta una vez a /ws.
// - Manda mensajes a rutas que empiezan con /app (los recibe ChatController).
// - Se suscribe a rutas que empiezan con /topic para recibir los mensajes de un canal en vivo.
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Broker simple en memoria: alcanza para desarrollo; en producción se puede
        // cambiar por RabbitMQ/ActiveMQ sin tocar el resto del código.
        registry.enableSimpleBroker("/topic");
        registry.setApplicationDestinationPrefixes("/app");
    }
}
