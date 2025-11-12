package com.growai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class GoalRequest {
    @NotBlank(message = "目标标题不能为空")
    private String title;

    private String description;

    private LocalDate dueDate;

    private String status; // ACTIVE, COMPLETED, ABANDONED
}