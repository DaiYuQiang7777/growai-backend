package com.growai.controller;

import com.growai.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    // TODO: 实现统计功能
    @GetMapping("/stats")
    public Result<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalGoals", 0);
        stats.put("completedGoals", 0);
        stats.put("totalStudyLogs", 0);
        stats.put("totalStudyMinutes", 0);
        stats.put("weeklyActiveDays", 0);
        return Result.success(stats);
    }

    // TODO: 实现进度功能
    @GetMapping("/progress")
    public Result<Map<String, Object>> getProgress() {
        Map<String, Object> progress = new HashMap<>();
        progress.put("completionRate", 0.0);
        progress.put("currentStreak", 0);
        progress.put("longestStreak", 0);
        return Result.success(progress);
    }
}