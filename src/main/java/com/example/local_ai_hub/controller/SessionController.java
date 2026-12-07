package com.example.local_ai_hub.controller;

import com.example.local_ai_hub.dto.CreateSessionRequest;
import com.example.local_ai_hub.dto.SessionResponse;
import com.example.local_ai_hub.dto.UpdateSessionRequest;
import com.example.local_ai_hub.service.SessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SessionResponse createSession(@Valid @RequestBody(required = false) CreateSessionRequest request) {
        if (request == null) {
            request = new CreateSessionRequest(null);
        }
        return sessionService.createSession(request);
    }

    @GetMapping
    public List<SessionResponse> getAllSessions() {
        return sessionService.getAllSessions();
    }

    @PutMapping("/{id}")
    public SessionResponse renameSession(@PathVariable Long id, @Valid @RequestBody UpdateSessionRequest request) {
        return sessionService.renameSession(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSession(@PathVariable Long id) {
        sessionService.deleteSession(id);
    }
}
