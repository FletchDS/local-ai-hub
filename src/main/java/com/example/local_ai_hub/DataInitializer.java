package com.example.local_ai_hub;

import com.example.local_ai_hub.entity.ChatSession;
import com.example.local_ai_hub.entity.User;
import com.example.local_ai_hub.entity.enums.UserRole;
import com.example.local_ai_hub.repository.ChatSessionRepository;
import com.example.local_ai_hub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ChatSessionRepository sessionRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User testUser = User.builder()
                    .username("testuser")
                    .password("password") // Позже захэшируем
                    .role(UserRole.ROLE_USER)
                    .build();
            userRepository.save(testUser);

            ChatSession session = ChatSession.builder()
                    .title("Тестовый диалог")
                    .user(testUser)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();
            sessionRepository.save(session);

            System.out.println("✅ Тестовые данные созданы! Session ID = 1");
        }
    }
}
