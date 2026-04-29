package com.myworkout.service.impl;

import com.myworkout.entity.WorkoutDetails;
import com.myworkout.entity.WorkoutSession;
import com.myworkout.mapper.WorkoutDetailsMapper;
import com.myworkout.mapper.WorkoutSessionMapper;
import com.myworkout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 运动记录 Service 实现类
 */
@Service
public class WorkoutServiceImpl implements WorkoutService {

    @Autowired
    private WorkoutSessionMapper workoutSessionMapper;

    @Autowired
    private WorkoutDetailsMapper workoutDetailsMapper;

    @Override
    public Long submitWorkout(WorkoutSession session, List<WorkoutDetails> details) {
        // TODO: 补充业务逻辑
        // 1. 插入 workout_session 主表，获取自增 ID
        // 2. 为每条 detail 设置 sessionId
        // 3. 批量插入 workout_details
        // 4. 返回 sessionId
        return null;
    }

    @Override
    public Map<String, Object> listWorkouts(Long userId, LocalDate startDate, LocalDate endDate,
                                            Integer workoutType, String subType,
                                            Integer pageNum, Integer pageSize) {
        // TODO: 补充业务逻辑
        // 1. 构建查询条件，分页查询 workout_session
        // 2. 根据 sessionId 批量查询 workout_details
        // 3. 组装返回结果（total, pageNum, pageSize, list）
        return null;
    }
}
