package com.growai.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StudyLogResponse {
    private Long id;
    private Long userId;
    private Long goalId;
    private String content;
    private Integer studyDurationMinutes;
    private LocalDate logDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}