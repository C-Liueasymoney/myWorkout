package com.myworkout.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 运动详情拓展表实体类
 * 对应数据库表: workout_details
 *
 * detail_data 字段为 JSON 类型，存储不同运动类型的专属数据。
 * 通过 JacksonTypeHandler 自动完成 JSON <-> Object 的序列化/反序列化。
 */
@Data
@TableName(value = "workout_details", autoResultMap = true)
public class WorkoutDetails {

    /** 主键自增 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 关联 workout_session.id */
    private Long sessionId;

    /** 具体运动/动作名称 */
    private String subType;

    /**
     * 按运动类型存储的专属字段(JSON格式)
     * 有氧: CardioDetailData
     * 力量: StrengthDetailData
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Object detailData;

    /** 创建时间 */
    private LocalDateTime createdTime;

    /** 更新时间 */
    private LocalDateTime updatedTime;
}
