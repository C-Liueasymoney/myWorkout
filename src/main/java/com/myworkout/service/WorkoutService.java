package com.myworkout.service;

import com.myworkout.entity.WorkoutSession;
import com.myworkout.entity.WorkoutDetails;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 运动记录 Service 接口
 */
public interface WorkoutService {

    /**
     * 提交运动记录（主表 + 详情）
     *
     * @param session 运动记录主表数据
     * @param details 运动详情列表
     * @return 新创建的 session ID
     */
    Long submitWorkout(WorkoutSession session, List<WorkoutDetails> details);

    /**
     * 分页查询运动记录列表（含详情）
     *
     * @param userId      用户ID
     * @param startDate   起始日期（可选）
     * @param endDate     结束日期（可选）
     * @param workoutType 运动类型（可选）
     * @param subType     具体运动名称（可选）
     * @param pageNum     页码
     * @param pageSize    每页条数
     * @return 分页结果
     */
    Map<String, Object> listWorkouts(Long userId, LocalDate startDate, LocalDate endDate,
                                     Integer workoutType, String subType,
                                     Integer pageNum, Integer pageSize);
}
