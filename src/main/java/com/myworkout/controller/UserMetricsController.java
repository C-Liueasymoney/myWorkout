package com.myworkout.controller;

import com.myworkout.common.Result;
import com.myworkout.entity.UserMetricsLog;
import com.myworkout.service.UserMetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 身体指标 Controller
 */
@RestController
@RequestMapping("/api/metrics")
public class UserMetricsController {

    @Autowired
    private UserMetricsService userMetricsService;

    /**
     * 3.1.3 记录今日身体指标
     * POST /api/metrics
     */
    @PostMapping
    public Result<Void> recordMetrics(@RequestBody UserMetricsLog metricsLog) {
        userMetricsService.recordMetrics(metricsLog);
        return Result.success();
    }

    /**
     * 3.1.4 获取历史指标趋势
     * POST /api/metrics/history
     */
    @PostMapping("/history")
    public Result<List<UserMetricsLog>> getMetricsHistory(@RequestBody Map<String, Object> params) {
        Long userId = Long.valueOf(params.get("userId").toString());
        LocalDate startDate = LocalDate.parse(params.get("startDate").toString());
        LocalDate endDate = LocalDate.parse(params.get("endDate").toString());

        List<UserMetricsLog> history = userMetricsService.getMetricsHistory(userId, startDate, endDate);
        return Result.success(history);
    }
}
