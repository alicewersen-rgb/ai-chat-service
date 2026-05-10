package com.example.ai_chat_service.Model;

public record ChatRequest(
        String personality,
        String message,
        String sessionId
) {}