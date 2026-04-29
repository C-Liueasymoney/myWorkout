package com.myworkout.controller;

import com.myworkout.common.Result;
import com.myworkout.entity.WorkoutDetails;
import com.myworkout.entity.WorkoutSession;
import com.myworkout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 运动记录 Controller
 */
@RestController
@RequestMapping("/api/workout")
public class WorkoutController {

    @Autowired
    private WorkoutService workoutService;

    /**
     * 3.2.1 提交运动记录
     * POST /api/workout
     */
    @PostMapping
    @SuppressWarnings("unchecked")
    public Result<Map<String, Object>> submitWorkout(@RequestBody Map<String, Object> params) {
        // 从请求体中解析 session 和 details
        // TODO: 后续可替换为专用的 Request DTO 类
        WorkoutSession session = new WorkoutSession();
        session.setUserId(Long.valueOf(params.get("userId").toString()));
        session.setWorkoutDate(LocalDate.parse(params.get("workoutDate").toString()));
        session.setWorkoutType(Integer.valueOf(params.get("workoutType").toString()));
        session.setNotes((String) params.get("notes"));

        List<WorkoutDetails> details = new java.util.ArrayList<>();
        List<Map<String, Object>> detailList = (List<Map<String, Object>>) params.get("details");
        if (detailList != null) {
            for (Map<String, Object> d : detailList) {
                WorkoutDetails detail = new WorkoutDetails();
                detail.setSubType((String) d.get("subType"));
                detail.setDetailData(d.get("detailData"));
                details.add(detail);
            }
        }

        Long sessionId = workoutService.submitWorkout(session, details);
        return Result.success(Map.of("sessionId", sessionId));
    }

    /**
     * 3.2.2 查询运动记录列表
     * POST /api/workout/list
     */
    @PostMapping("/list")
    public Result<Map<String, Object>> listWorkouts(@RequestBody Map<String, Object> params) {
        Long userId = Long.valueOf(params.get("userId").toString());
        LocalDate startDate = params.get("startDate") != null ? LocalDate.parse(params.get("startDate").toString()) : null;
        LocalDate endDate = params.get("endDate") != null ? LocalDate.parse(params.get("endDate").toString()) : null;
        Integer workoutType = params.get("workoutType") != null ? Integer.valueOf(params.get("workoutType").toString()) : null;
        String subType = (String) params.get("subType");
        Integer pageNum = params.get("pageNum") != null ? Integer.valueOf(params.get("pageNum").toString()) : 1;
        Integer pageSize = params.get("pageSize") != null ? Integer.valueOf(params.get("pageSize").toString()) : 10;

        Map<String, Object> result = workoutService.listWorkouts(userId, startDate, endDate, workoutType, subType, pageNum, pageSize);
        return Result.success(result);
    }
}
