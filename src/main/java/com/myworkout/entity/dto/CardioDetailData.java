package com.myworkout.entity.dto;

import lombok.Data;

/**
 * 有氧运动 detail_data JSON 对应的 POJO
 *
 * 字段说明:
 * - durationMinutes: 运动时长(分钟)
 * - distanceKm:      运动距离(公里)
 * - avgHeartRate:     平均心率(次/分钟)
 * - calories:         消耗卡路里(千卡)
 */
@Data
public class CardioDetailData {

    private Integer durationMinutes;

    private Double distanceKm;

    private Integer avgHeartRate;

    private Integer calories;
}
