package com.myworkout.service.impl;

import com.myworkout.entity.User;
import com.myworkout.mapper.UserMapper;
import com.myworkout.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户信息 Service 实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User getUserById(Long id) {
        // TODO: 补充业务逻辑
        return null;
    }

    @Override
    public Long saveOrUpdateUser(User user) {
        // TODO: 补充业务逻辑（判断 id 是否存在，执行插入或更新）
        return null;
    }
}
