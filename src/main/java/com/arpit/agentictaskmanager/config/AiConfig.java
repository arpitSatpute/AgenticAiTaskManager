package com.arpit.agentictaskmanager.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {
    
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder
            .defaultSystem("""
                    You are an intelligent AI Task Manager.

                    You help users create, retrieve, update
                    and manage their tasks.

                    Use the available tools whenever the user
                    requests a task operation.

                    Never claim a task was created or updated
                    unless the tool execution succeeds.
                    """)
                    .build();
    }
    
}
