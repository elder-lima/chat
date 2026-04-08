package dev.elder.chat;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;

@Controller
public class ChatController {

    // 1. Método recebe mensagem
    // 2. Você processa (ex: adiciona timestamp)
    // 3. Retorna um objeto
    // O Spring:
    //   converte para JSON
    //   envia para /topic/chat/{room}

    @MessageMapping("/chat.send/{room}") // recebe mensagem do cliente
    @SendTo("/topic/chat/{room}")  // envia resposta para os inscritos
    public ChatMessage sendToRoom(@DestinationVariable String room, ChatMessage message) {
        message.setTimestamp(LocalDateTime.now());
        return message;
    }

}
