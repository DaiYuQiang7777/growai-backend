package com.growai.service;

import com.growai.dto.StudyLogRequest;
import com.growai.dto.StudyLogResponse;

import java.time.LocalDate;
import java.util.List;

public interface StudyLogService {
    List<StudyLogResponse> getAllLogs(Long userId, Integer page, Integer size);
    
    List<StudyLogResponse> getLogsByDateRange(Long userId, LocalDate startDate, LocalDate endDate);
    
    StudyLogResponse getLogById(Long id, Long userId);
    
    StudyLogResponse createLog(StudyLogRequest logRequest, Long userId);
    
    StudyLogResponse updateLog(Long id, StudyLogRequest logRequest, Long userId);
    
    void deleteLog(Long id, Long userId);
    
    List<StudyLogResponse> getLogsByDate(Long userId, LocalDate logDate);
}