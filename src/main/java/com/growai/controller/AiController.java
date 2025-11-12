package com.growai.controller;

import com.growai.common.Result;
import com.growai.dto.AiQuestionRequest;
import com.growai.dto.AiQuestionResponse;
import com.growai.service.AiService;
import com.growai.util.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.security.Principal;

@RestController
@RequestMapping("/api/v1/ai")
@Validated
public class AiController {

    @Autowired
    private AiService aiService;

    @PostMapping("/ask")
    public Result<AiQuestionResponse> ask(@Valid @RequestBody AiQuestionRequest request, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        AiQuestionResponse response = aiService.askQuestion(request, userId);
        return Result.success(response);
    }
}