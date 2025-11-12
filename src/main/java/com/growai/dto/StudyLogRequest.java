package com.growai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class StudyLogRequest {
    private Long goalId; // 可选关联目标

    @NotBlank(message = "学习内容不能为空")
    private String content;

    @NotNull(message = "学习时长不能为空")
    private Integer studyDurationMinutes;

    @NotNull(message = "日志日期不能为空")
    private LocalDate logDate;
}