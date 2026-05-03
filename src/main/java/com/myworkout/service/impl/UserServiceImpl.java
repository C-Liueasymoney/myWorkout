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
        return userMapper.selectById(id);
    }

    @Override
    public int saveOrUpdateUser(User user) {
        // 直接调用 mapper 层的自定义 sql 完成插入或更新，并返回影响的行数
        return userMapper.saveOrUpdate(user);
    }
}
