package com.myworkout.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.myworkout.entity.User;
import org.apache.ibatis.annotations.Param;

/**
 * 用户信息 Mapper 接口
 */
public interface UserMapper extends BaseMapper<User> {

    /**
     * 插入或更新用户（基于 MySQL ON DUPLICATE KEY UPDATE）
     *
     * @param user 用户实体
     * @return 影响行数
     */
    int saveOrUpdate(@Param("user") User user);
}
