package com.growai.service;

import com.growai.dto.AiQuestionRequest;
import com.growai.dto.AiQuestionResponse;

public interface AiService {
    AiQuestionResponse askQuestion(AiQuestionRequest request, Long userId);
}