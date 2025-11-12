package com.growai.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.growai.dto.StudyLogRequest;
import com.growai.dto.StudyLogResponse;
import com.growai.entity.StudyLog;
import com.growai.mapper.StudyLogMapper;
import com.growai.service.StudyLogService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudyLogServiceImpl implements StudyLogService {

    @Autowired
    private StudyLogMapper studyLogMapper;

    @Override
    public List<StudyLogResponse> getAllLogs(Long userId, Integer page, Integer size) {
        // 简单实现，不分页
        List<StudyLog> logs = studyLogMapper.findByUserId(userId);
        List<StudyLogResponse> responses = new ArrayList<>();
        
        for (StudyLog log : logs) {
            StudyLogResponse response = new StudyLogResponse();
            BeanUtils.copyProperties(log, response);
            responses.add(response);
        }
        
        return responses;
    }

    @Override
    public List<StudyLogResponse> getLogsByDateRange(Long userId, LocalDate startDate, LocalDate endDate) {
        List<StudyLog> logs = studyLogMapper.findByUserIdAndDateRange(userId, startDate, endDate);
        List<StudyLogResponse> responses = new ArrayList<>();
        
        for (StudyLog log : logs) {
            StudyLogResponse response = new StudyLogResponse();
            BeanUtils.copyProperties(log, response);
            responses.add(response);
        }
        
        return responses;
    }

    @Override
    public StudyLogResponse getLogById(Long id, Long userId) {
        QueryWrapper<StudyLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id).eq("user_id", userId);
        StudyLog log = studyLogMapper.selectOne(queryWrapper);
        
        if (log == null) {
            throw new RuntimeException("日志不存在或不属于当前用户");
        }
        
        StudyLogResponse response = new StudyLogResponse();
        BeanUtils.copyProperties(log, response);
        return response;
    }

    @Override
    public StudyLogResponse createLog(StudyLogRequest logRequest, Long userId) {
        StudyLog log = new StudyLog();
        BeanUtils.copyProperties(logRequest, log);
        log.setUserId(userId);
        log.setCreatedAt(LocalDateTime.now());
        log.setUpdatedAt(LocalDateTime.now());
        
        studyLogMapper.insert(log);
        
        StudyLogResponse response = new StudyLogResponse();
        BeanUtils.copyProperties(log, response);
        return response;
    }

    @Override
    public StudyLogResponse updateLog(Long id, StudyLogRequest logRequest, Long userId) {
        QueryWrapper<StudyLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id).eq("user_id", userId);
        StudyLog existingLog = studyLogMapper.selectOne(queryWrapper);
        
        if (existingLog == null) {
            throw new RuntimeException("日志不存在或不属于当前用户");
        }
        
        BeanUtils.copyProperties(logRequest, existingLog, "id", "userId", "createdAt");
        existingLog.setUpdatedAt(LocalDateTime.now());
        
        studyLogMapper.updateById(existingLog);
        
        StudyLogResponse response = new StudyLogResponse();
        BeanUtils.copyProperties(existingLog, response);
        return response;
    }

    @Override
    public void deleteLog(Long id, Long userId) {
        QueryWrapper<StudyLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("id", id).eq("user_id", userId);
        int result = studyLogMapper.delete(queryWrapper);
        
        if (result == 0) {
            throw new RuntimeException("日志不存在或不属于当前用户");
        }
    }

    @Override
    public List<StudyLogResponse> getLogsByDate(Long userId, LocalDate logDate) {
        List<StudyLog> logs = studyLogMapper.findByUserIdAndLogDate(userId, logDate);
        List<StudyLogResponse> responses = new ArrayList<>();
        
        for (StudyLog log : logs) {
            StudyLogResponse response = new StudyLogResponse();
            BeanUtils.copyProperties(log, response);
            responses.add(response);
        }
        
        return responses;
    }
}