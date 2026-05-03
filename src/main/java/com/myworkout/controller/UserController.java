package com.myworkout.controller;

import com.myworkout.common.Result;
import com.myworkout.entity.User;
import com.myworkout.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 用户信息 Controller
 */
@Slf4j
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
    @PostMapping("/saveOrUpdate")
    public Result<Long> saveOrUpdateUser(@Validated @RequestBody User user) {
        int affectedRows = userService.saveOrUpdateUser(user);
        if (affectedRows > 0) {
            // 操作成功，返回 user 对象的 ID（MyBatis 已自动回填）
            return Result.success(user.getId());
        } else {
            // MySQL 可能会在数据完全没有变化的情况下返回 0
            // 这里统一抛出失败或业务逻辑按需处理
            return Result.fail("保存或更新用户信息失败");
        }
    }
}
