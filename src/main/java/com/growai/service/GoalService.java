package com.growai.service;

import com.growai.dto.GoalRequest;
import com.growai.dto.GoalResponse;

import java.util.List;

public interface GoalService {
    List<GoalResponse> getAllGoals(Long userId);
    
    GoalResponse getGoalById(Long id, Long userId);
    
    GoalResponse createGoal(GoalRequest goalRequest, Long userId);
    
    GoalResponse updateGoal(Long id, GoalRequest goalRequest, Long userId);
    
    void deleteGoal(Long id, Long userId);
    
    List<GoalResponse> getGoalsByStatus(Long userId, String status);
}