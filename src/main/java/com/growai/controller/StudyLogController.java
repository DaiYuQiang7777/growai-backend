package com.growai.controller;

import com.growai.common.Result;
import com.growai.dto.StudyLogRequest;
import com.growai.dto.StudyLogResponse;
import com.growai.service.StudyLogService;
import com.growai.util.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/logs")
@Validated
public class StudyLogController {

    @Autowired
    private StudyLogService studyLogService;

    @GetMapping
    public Result<List<StudyLogResponse>> getAllLogs(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        List<StudyLogResponse> logs = studyLogService.getAllLogs(userId, page, size);
        return Result.success(logs);
    }

    @PostMapping
    public Result<StudyLogResponse> createLog(@Valid @RequestBody StudyLogRequest logRequest, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        StudyLogResponse response = studyLogService.createLog(logRequest, userId);
        return Result.success(response);
    }

    @GetMapping("/{id}")
    public Result<StudyLogResponse> getLog(@PathVariable Long id, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        StudyLogResponse response = studyLogService.getLogById(id, userId);
        return Result.success(response);
    }

    @PutMapping("/{id}")
    public Result<StudyLogResponse> updateLog(@PathVariable Long id, @Valid @RequestBody StudyLogRequest logRequest, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        StudyLogResponse response = studyLogService.updateLog(id, logRequest, userId);
        return Result.success(response);
    }

    @DeleteMapping("/{id}")
    public Result<?> deleteLog(@PathVariable Long id, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        studyLogService.deleteLog(id, userId);
        return Result.success("日志删除成功");
    }

    @GetMapping("/date/{logDate}")
    public Result<List<StudyLogResponse>> getLogsByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate logDate,
            Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        List<StudyLogResponse> logs = studyLogService.getLogsByDate(userId, logDate);
        return Result.success(logs);
    }
}