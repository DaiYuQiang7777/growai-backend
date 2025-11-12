package com.growai.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class GoalResponse {
    private Long id;
    private Long userId;
    private String title;
    private String description;
    private LocalDate dueDate;
    private String status; // ACTIVE, COMPLETED, ABANDONED
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}