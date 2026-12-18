package com.arpit.agentictaskmanager.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.arpit.agentictaskmanager.service.TaskService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AiChatService {

    private final ChatClient chatClient;
    private final TaskService taskService;


    public String chat(String message) {
        return chatClient.prompt()
                .user(message)
                .tools(taskService)
                .call()
                .content();
    }

}
