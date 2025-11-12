package com.growai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.qwen.QwenChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Value("${ai.qwen.api-key:}")
    private String apiKey;

    @Bean
    public QwenChatModel qwenChatModel() {
        // 创建 QwenChatModel 实例
        // 注意：这里假设使用 Spring AI Alibaba 的 Qwen 实现
        // 实际实现可能需要根据具体 SDK 进行调整
        return new QwenChatModel(/* 参数根据实际 SDK 配置 */);
    }

    @Bean
    public ChatClient chatClient(QwenChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }
}