package com.myworkout.service;

import com.myworkout.entity.User;

/**
 * 用户信息 Service 接口
 */
public interface UserService {

    /**
     * 根据 ID 获取用户信息
     *
     * @param id 用户ID
     * @return 用户实体
     */
    User getUserById(Long id);

    /**
     * 创建或更新用户信息
     * 若 user.id 为空则新建，否则更新
     *
     * @param user 用户信息
     * @return 用户ID
     */
    Long saveOrUpdateUser(User user);
}
