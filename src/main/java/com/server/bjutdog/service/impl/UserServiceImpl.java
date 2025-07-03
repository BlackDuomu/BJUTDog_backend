package com.server.bjutdog.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.config.JwtUtils;
import com.server.bjutdog.entity.User;
import com.server.bjutdog.mapper.UserMapper;
import com.server.bjutdog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public void register(String username, String password, String phone, String email) {
        // 检查用户名是否已存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        User existUser = getOne(queryWrapper);
        if (existUser != null) {
            throw new RuntimeException("用户名已存在");
        }

        // 检查手机号是否已存在
        if (StrUtil.isNotBlank(phone)) {
            queryWrapper.clear();
            queryWrapper.eq("phone", phone);
            existUser = getOne(queryWrapper);
            if (existUser != null) {
                throw new RuntimeException("手机号已注册");
            }
        }

        // 创建新用户
        User user = new User();
        user.setUsername(username);
        user.setPassword(DigestUtil.md5Hex(password)); // MD5加密密码
        user.setPhone(phone);
        user.setEmail(email);
        user.setNickname(username);
        user.setStatus(1); // 启用状态
        user.setGender(0); // 未知性别

        save(user);
    }

    @Override
    public String login(String loginField, String password) {
        // 查找用户 - 支持用户名或手机号登录
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.and(wrapper -> wrapper.eq("username", loginField).or().eq("phone", loginField));
        User user = getOne(queryWrapper);

        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        if (user.getStatus() == 0) {
            throw new RuntimeException("账号已被禁用");
        }

        // 验证密码
        String encryptedPassword = DigestUtil.md5Hex(password);
        if (!encryptedPassword.equals(user.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        // 生成JWT token
        return jwtUtils.generateToken(user.getUsername());
    }

    @Override
    public User getUserByUsername(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return getOne(queryWrapper);
    }

    @Override
    public void updateUserInfo(User user) {
        updateById(user);
    }
}
