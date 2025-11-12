package com.growai.controller;

import com.growai.common.Result;
import com.growai.dto.GoalRequest;
import com.growai.dto.GoalResponse;
import com.growai.service.GoalService;
import com.growai.util.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/goals")
@Validated
public class GoalController {

    @Autowired
    private GoalService goalService;

    @GetMapping
    public Result<List<GoalResponse>> getAllGoals(Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        List<GoalResponse> goals = goalService.getAllGoals(userId);
        return Result.success(goals);
    }

    @PostMapping
    public Result<GoalResponse> createGoal(@Valid @RequestBody GoalRequest goalRequest, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        GoalResponse response = goalService.createGoal(goalRequest, userId);
        return Result.success(response);
    }

    @GetMapping("/{id}")
    public Result<GoalResponse> getGoal(@PathVariable Long id, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        GoalResponse response = goalService.getGoalById(id, userId);
        return Result.success(response);
    }

    @PutMapping("/{id}")
    public Result<GoalResponse> updateGoal(@PathVariable Long id, @Valid @RequestBody GoalRequest goalRequest, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        GoalResponse response = goalService.updateGoal(id, goalRequest, userId);
        return Result.success(response);
    }

    @DeleteMapping("/{id}")
    public Result<?> deleteGoal(@PathVariable Long id, Principal principal) {
        Long userId = SecurityUtil.getCurrentUserId(principal);
        goalService.deleteGoal(id, userId);
        return Result.success("目标删除成功");
    }
}