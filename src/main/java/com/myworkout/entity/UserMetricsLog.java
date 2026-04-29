package com.myworkout.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 身体指标日志实体类
 * 对应数据库表: user_metrics_log
 */
@Data
@TableName("user_metrics_log")
public class UserMetricsLog {

    /** 主键自增 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 用户ID */
    private Long userId;

    /** 记录日期 */
    private LocalDate logDate;

    /** 体重(kg) */
    private BigDecimal weight;

    /** 根据身高体重计算出的 BMI */
    private BigDecimal bmi;

    /** 体脂率(%) */
    private BigDecimal bodyFatRate;

    /** 腰围(cm) */
    private BigDecimal waistline;

    /** 创建时间 */
    private LocalDateTime createdTime;

    /** 更新时间 */
    private LocalDateTime updatedTime;
}
