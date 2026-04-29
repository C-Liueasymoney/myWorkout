package com.myworkout.entity.dto;

import lombok.Data;

/**
 * 力量训练 detail_data JSON 对应的 POJO
 *
 * 字段说明:
 * - sets:             组数
 * - reps:             每组次数
 * - weightKg:         负重(kg)
 * - restTimeSeconds:  组间休息时间(秒)
 */
@Data
public class StrengthDetailData {

    private Integer sets;

    private Integer reps;

    private Double weightKg;

    private Integer restTimeSeconds;
}
