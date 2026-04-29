package com.myworkout.service.impl;

import com.myworkout.entity.UserMetricsLog;
import com.myworkout.mapper.UserMetricsLogMapper;
import com.myworkout.mapper.UserMapper;
import com.myworkout.service.UserMetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * 身体指标 Service 实现类
 */
@Service
public class UserMetricsServiceImpl implements UserMetricsService {

    @Autowired
    private UserMetricsLogMapper userMetricsLogMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public void recordMetrics(UserMetricsLog metricsLog) {
        // TODO: 补充业务逻辑
        // 1. 根据 userId 查询用户身高
        // 2. 计算 BMI = weight(kg) / (height(m) * height(m))
        // 3. 写入 user_metrics_log 表
    }

    @Override
    public List<UserMetricsLog> getMetricsHistory(Long userId, LocalDate startDate, LocalDate endDate) {
        // TODO: 补充业务逻辑（按 userId 和日期范围查询）
        return null;
    }
}
