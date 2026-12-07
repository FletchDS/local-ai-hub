package com.example.local_ai_hub.controller;

import com.example.local_ai_hub.dto.ChatMessageDto;
import com.example.local_ai_hub.dto.ChatRequest;
import com.example.local_ai_hub.dto.ChatResponse;
import com.example.local_ai_hub.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions/{sessionId}/messages")
@RequiredArgsConstructor
public class MessageController {

    private final ChatService chatService;

    // 1. Получить историю сообщений конкретной сессии
    @GetMapping
    public List<ChatMessageDto> getMessages(@PathVariable Long sessionId) {
        return chatService.getMessages(sessionId);
    }

    // 2. Отправить новое сообщение и получить ответ от ИИ
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChatResponse sendMessage(@PathVariable Long sessionId,
                                    @Valid @RequestBody ChatRequest request) {
        return chatService.sendMessage(sessionId, request);
    }
}