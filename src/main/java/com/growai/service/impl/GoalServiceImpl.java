package com.growai.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.growai.dto.GoalRequest;
import com.growai.dto.GoalResponse;
import com.growai.entity.Goal;
import com.growai.mapper.GoalMapper;
import com.growai.service.GoalService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class GoalServiceImpl implements GoalService {

    @Autowired
    private GoalMapper goalMapper;

    @Override
    public List<GoalResponse> getAllGoals(Long userId) {
        List<Goal> goals = goalMapper.findByUserId(userId);
        List<GoalResponse> responses = new ArrayList<>();
        
        for (Goal goal : goals) {
            GoalResponse response = new GoalResponse();
            BeanUtils.copyProperties(goal, response);
            responses.add(response);
        }
        
        return responses;
    }

    @Override
    public GoalResponse getGoalById(Long id, Long userId) {
        QueryWrapper<Goal> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id).eq("user_id", userId);
        Goal goal = goalMapper.selectOne(queryWrapper);
        
        if (goal == null) {
            throw new RuntimeException("目标不存在或不属于当前用户");
        }
        
        GoalResponse response = new GoalResponse();
        BeanUtils.copyProperties(goal, response);
        return response;
    }

    @Override
    public GoalResponse createGoal(GoalRequest goalRequest, Long userId) {
        Goal goal = new Goal();
        BeanUtils.copyProperties(goalRequest, goal);
        goal.setUserId(userId);
        goal.setStatus(goalRequest.getStatus() != null ? goalRequest.getStatus() : "ACTIVE");
        goal.setCreatedAt(LocalDateTime.now());
        goal.setUpdatedAt(LocalDateTime.now());
        
        goalMapper.insert(goal);
        
        GoalResponse response = new GoalResponse();
        BeanUtils.copyProperties(goal, response);
        return response;
    }

    @Override
    public GoalResponse updateGoal(Long id, GoalRequest goalRequest, Long userId) {
        QueryWrapper<Goal> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id).eq("user_id", userId);
        Goal existingGoal = goalMapper.selectOne(queryWrapper);
        
        if (existingGoal == null) {
            throw new RuntimeException("目标不存在或不属于当前用户");
        }
        
        BeanUtils.copyProperties(goalRequest, existingGoal, "id", "userId", "createdAt");
        existingGoal.setUpdatedAt(LocalDateTime.now());
        
        goalMapper.updateById(existingGoal);
        
        GoalResponse response = new GoalResponse();
        BeanUtils.copyProperties(existingGoal, response);
        return response;
    }

    @Override
    public void deleteGoal(Long id, Long userId) {
        QueryWrapper<Goal> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id).eq("user_id", userId);
        int result = goalMapper.delete(queryWrapper);
        
        if (result == 0) {
            throw new RuntimeException("目标不存在或不属于当前用户");
        }
    }

    @Override
    public List<GoalResponse> getGoalsByStatus(Long userId, String status) {
        List<Goal> goals = goalMapper.findByUserIdAndStatus(userId, status);
        List<GoalResponse> responses = new ArrayList<>();
        
        for (Goal goal : goals) {
            GoalResponse response = new GoalResponse();
            BeanUtils.copyProperties(goal, response);
            responses.add(response);
        }
        
        return responses;
    }
}