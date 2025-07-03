package com.server.bjutdog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.entity.Address;
import com.server.bjutdog.mapper.AddressMapper;
import com.server.bjutdog.service.AddressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 地址服务实现类
 */
@Service
public class AddressServiceImpl extends ServiceImpl<AddressMapper, Address> implements AddressService {

    @Override
    public List<Address> getAddressByUserId(Long userId) {
        QueryWrapper<Address> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("is_default");
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    @Transactional
    public boolean setDefaultAddress(Long userId, Long addressId) {
        // 先将该用户的所有地址设为非默认
        UpdateWrapper<Address> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("user_id", userId);
        updateWrapper.set("is_default", 0);
        update(updateWrapper);

        // 再将指定地址设为默认
        UpdateWrapper<Address> defaultWrapper = new UpdateWrapper<>();
        defaultWrapper.eq("id", addressId);
        defaultWrapper.eq("user_id", userId);
        defaultWrapper.set("is_default", 1);

        return update(defaultWrapper);
    }

    @Override
    public Address getDefaultAddress(Long userId) {
        QueryWrapper<Address> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("is_default", 1);
        return getOne(queryWrapper);
    }
}
