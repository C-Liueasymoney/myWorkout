package com.myworkout.service;

import com.myworkout.entity.UserMetricsLog;

import java.time.LocalDate;
import java.util.List;

/**
 * 身体指标 Service 接口
 */
public interface UserMetricsService {

    /**
     * 记录今日身体指标
     * 后端根据用户身高自动计算 BMI 并存入
     *
     * @param metricsLog 身体指标数据
     */
    void recordMetrics(UserMetricsLog metricsLog);

    /**
     * 获取历史指标趋势
     *
     * @param userId    用户ID
     * @param startDate 起始日期
     * @param endDate   结束日期
     * @return 指标记录列表
     */
    List<UserMetricsLog> getMetricsHistory(Long userId, LocalDate startDate, LocalDate endDate);
}
