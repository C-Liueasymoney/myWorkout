package com.myworkout.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 运动记录主表实体类
 * 对应数据库表: workout_session
 */
@Data
@TableName("workout_session")
public class WorkoutSession {

    /** 主键自增 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户ID */
    private Long userId;

    /** 运动日期 */
    private LocalDate workoutDate;

    /** 运动类型: 1-有氧, 2-力量 */
    private Integer workoutType;

    /** 备注/心得 */
    private String notes;

    /** 创建时间 */
    private LocalDateTime createdTime;

    /** 更新时间 */
    private LocalDateTime updatedTime;
}
