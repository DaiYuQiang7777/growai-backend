package com.growai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.growai.entity.Goal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoalMapper extends BaseMapper<Goal> {
    List<Goal> findByUserId(@Param("userId") Long userId);
    
    List<Goal> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") String status);
}