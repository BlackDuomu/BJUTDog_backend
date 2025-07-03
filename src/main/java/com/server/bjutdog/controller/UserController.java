package com.server.bjutdog.controller;

import com.server.bjutdog.common.Result;
import com.server.bjutdog.entity.User;
import com.server.bjutdog.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<String> register(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        String phone = params.get("phone");
        String email = params.get("email");

        if (username == null || username.trim().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (password == null || password.trim().isEmpty()) {
            return Result.error("密码不能为空");
        }

        userService.register(username, password, phone, email);
        return Result.success("注册成功");
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> params) {
        String phone = params.get("phone");
        String username = params.get("username");
        String password = params.get("password");

        // 支持手机号或用户名登录
        String loginField = phone != null ? phone : username;

        if (loginField == null || loginField.trim().isEmpty()) {
            return Result.error("请输入手机号或用户名");
        }
        if (password == null || password.trim().isEmpty()) {
            return Result.error("密码不能为空");
        }

        String token = userService.login(loginField, password);

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("loginField", loginField);

        return Result.success("登录成功", data);
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/info")
    public Result<User> getUserInfo(HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        User user = userService.getUserByUsername(username);
        if (user != null) {
            // 不返回密码信息
            user.setPassword(null);
        }
        return Result.success(user);
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/update")
    public Result<String> updateUserInfo(@RequestBody User user, HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        User currentUser = userService.getUserByUsername(username);

        if (currentUser == null) {
            return Result.error("用户不存在");
        }

        // 只允许更新部分字段
        currentUser.setNickname(user.getNickname());
        currentUser.setPhone(user.getPhone());
        currentUser.setEmail(user.getEmail());
        currentUser.setGender(user.getGender());
        currentUser.setAddress(user.getAddress());
        currentUser.setAvatar(user.getAvatar());

        userService.updateUserInfo(currentUser);
        return Result.success("更新成功");
    }
}
