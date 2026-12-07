package com.example.local_ai_hub.service;

import com.example.local_ai_hub.dto.CreateSessionRequest;
import com.example.local_ai_hub.dto.SessionResponse;
import com.example.local_ai_hub.dto.UpdateSessionRequest;
import com.example.local_ai_hub.entity.ChatSession;
import com.example.local_ai_hub.entity.User;
import com.example.local_ai_hub.exception.ResourceNotFoundException;
import com.example.local_ai_hub.mapper.ChatSessionMapper;
import com.example.local_ai_hub.repository.ChatSessionRepository;
import com.example.local_ai_hub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final ChatSessionRepository sessionRepository;
    private final UserRepository userRepository;
    private final ChatSessionMapper sessionMapper;

    private static final Long TEST_USER_ID = 1L;

    private User getCurrentUser() {
        return userRepository.findById(TEST_USER_ID)
                .orElseThrow(() -> new ResourceNotFoundException("Тестовый пользователь не найден. Убедитесь, что база инициализирована."));
    }

    @Transactional
    public SessionResponse createSession(CreateSessionRequest request) {
        User user = getCurrentUser();

        String title = (request.title() == null || request.title().isBlank())
                ? "Новый диалог"
                : request.title();

        ChatSession session = ChatSession.builder()
                .title(title)
                .user(user)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return sessionMapper.toDto(sessionRepository.save(session));
    }

    public List<SessionResponse> getAllSessions() {
        List<ChatSession> sessions = sessionRepository.findAllByUserIdOrderByUpdatedAtDesc(TEST_USER_ID);
        return sessionMapper.toDtoList(sessions);
    }

    @Transactional
    public SessionResponse renameSession(Long sessionId, UpdateSessionRequest request) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Чат с ID " + sessionId + " не найден"));

        // TODO: В будущем добавить проверку, что сессия принадлежит текущему юзеру

        session.setTitle(request.title());
        session.setUpdatedAt(LocalDateTime.now());

        return sessionMapper.toDto(sessionRepository.save(session));
    }

    @Transactional
    public void deleteSession(Long sessionId) {
        if (!sessionRepository.existsById(sessionId)) {
            throw new ResourceNotFoundException("Чат с ID " + sessionId + " не найден");
        }
        sessionRepository.deleteById(sessionId);
    }
}