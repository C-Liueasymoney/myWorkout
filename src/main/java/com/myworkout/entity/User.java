package com.myworkout.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用户信息实体类
 * 对应数据库表: user
 */
@Data
@TableName("user")
public class User {

    /** 主键自增 */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 昵称 */
    @NotBlank(message = "昵称不能为空")
    private String nickname;

    /** 性别: 0-未知, 1-男, 2-女 */
    private Integer gender;

    /** 出生日期 */
    private LocalDate birthday;

    /** 身高(cm) */
    private BigDecimal height;

    /** 体重(kg) */
    private BigDecimal weight;

    /** 创建时间 */
    private LocalDateTime createdTime;

    /** 更新时间 */
    private LocalDateTime updatedTime;
}
