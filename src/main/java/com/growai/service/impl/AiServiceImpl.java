package com.growai.service.impl;

import com.growai.dto.AiQuestionRequest;
import com.growai.dto.AiQuestionResponse;
import com.growai.service.AiService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AiServiceImpl implements AiService {

    @Autowired
    private ChatClient chatClient;

    @Override
    public AiQuestionResponse askQuestion(AiQuestionRequest request, Long userId) {
        // 使用 Spring AI 调用 AI 模型
        String response = chatClient
                .prompt()
                .user(request.getQuestion())
                .call()
                .content();

        AiQuestionResponse aiResponse = new AiQuestionResponse();
        aiResponse.setAnswer(response);
        return aiResponse;
    }
}