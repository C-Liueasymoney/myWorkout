package com.myworkout.controller;

import com.myworkout.common.Result;
import com.myworkout.entity.User;
import com.myworkout.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户信息 Controller
 */
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 3.1.1 获取用户信息
     * GET /api/user/{id}
     */
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return Result.success(user);
    }

    /**
     * 3.1.2 创建/更新用户信息
     * POST /api/user
     */
    @PostMapping
    public Result<Long> saveOrUpdateUser(@RequestBody User user) {
        Long userId = userService.saveOrUpdateUser(user);
        return Result.success(userId);
    }
}
