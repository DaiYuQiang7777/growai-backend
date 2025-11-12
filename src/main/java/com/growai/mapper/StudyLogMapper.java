package com.growai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.growai.entity.StudyLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface StudyLogMapper extends BaseMapper<StudyLog> {
    List<StudyLog> findByUserId(@Param("userId") Long userId);
    
    List<StudyLog> findByUserIdAndDateRange(
        @Param("userId") Long userId, 
        @Param("startDate") LocalDate startDate, 
        @Param("endDate") LocalDate endDate
    );
    
    List<StudyLog> findByUserIdAndLogDate(@Param("userId") Long userId, @Param("logDate") LocalDate logDate);
}