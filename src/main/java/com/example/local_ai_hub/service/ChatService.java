package com.example.local_ai_hub.service;

import com.example.local_ai_hub.dto.ChatMessageDto;
import com.example.local_ai_hub.dto.ChatRequest;
import com.example.local_ai_hub.dto.ChatResponse;
import com.example.local_ai_hub.entity.ChatMessage;
import com.example.local_ai_hub.entity.ChatSession;
import com.example.local_ai_hub.entity.enums.MessageRole;
import com.example.local_ai_hub.exception.ResourceNotFoundException;
import com.example.local_ai_hub.mapper.ChatMessageMapper;
import com.example.local_ai_hub.repository.ChatMessageRepository;
import com.example.local_ai_hub.repository.ChatSessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient.Builder chatClientBuilder;
    private final ChatSessionRepository sessionRepository;
    private final ChatMessageRepository messageRepository;
    private final ChatMessageMapper messageMapper;

    public List<ChatMessageDto> getMessages(Long sessionId) {
        if (!sessionRepository.existsById(sessionId)) {
            throw new ResourceNotFoundException("Сессия с ID " + sessionId + " не найдена");
        }

        List<ChatMessage> messages = messageRepository.findAllBySessionIdOrderByCreatedAtAsc(sessionId);
        return messageMapper.toDtoList(messages);
    }

    @Transactional
    public ChatResponse sendMessage(Long sessionId, ChatRequest request) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Сессия с ID " + sessionId + " не найдена"));

        ChatMessage userMsg = ChatMessage.builder()
                .session(session)
                .role(MessageRole.USER)
                .content(request.message())
                .createdAt(LocalDateTime.now())
                .build();
        messageRepository.save(userMsg);

        ChatClient chatClient = chatClientBuilder.build();
        String replyText = chatClient.prompt()
                .user(request.message())
                .call()
                .content();

        ChatMessage aiMsg = ChatMessage.builder()
                .session(session)
                .role(MessageRole.ASSISTANT)
                .content(replyText)
                .createdAt(LocalDateTime.now())
                .build();
        messageRepository.save(aiMsg);

        session.setUpdatedAt(LocalDateTime.now());
        sessionRepository.save(session);

        return new ChatResponse(replyText);
    }
}
