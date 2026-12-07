package com.example.local_ai_hub.mapper;

import com.example.local_ai_hub.dto.SessionResponse;
import com.example.local_ai_hub.entity.ChatSession;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatSessionMapper {
    SessionResponse toDto(ChatSession session);
    List<SessionResponse> toDtoList(List<ChatSession> sessions);
}