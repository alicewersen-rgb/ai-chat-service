package com.example.ai_chat_service.Controller;

import com.example.ai_chat_service.Model.ChatResponse;
import com.example.ai_chat_service.Service.ChatService;
import com.example.ai_chat_service.Model.ChatRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return chatService.chat(request);
    }

    @GetMapping("/test")
    public String test() {
        return "API is working";
    }
}