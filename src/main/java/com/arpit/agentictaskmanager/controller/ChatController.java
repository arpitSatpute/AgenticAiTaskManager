package com.arpit.agentictaskmanager.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.arpit.agentictaskmanager.service.AiChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChatController {

    private final AiChatService aiChatService;

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        return aiChatService.chat(message);
    }
}
