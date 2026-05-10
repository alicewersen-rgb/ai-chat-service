package com.example.ai_chat_service.Service;

import com.example.ai_chat_service.Model.ChatRequest;
import com.example.ai_chat_service.Model.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public ChatResponse chat(ChatRequest request) {
        return new ChatResponse("Du sa: " + request.message());
    }
}