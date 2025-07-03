package com.server.bjutdog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.server.bjutdog.entity.Address;

import java.util.List;

/**
 * 地址服务接口
 */
public interface AddressService extends IService<Address> {

    /**
     * 根据用户ID获取地址列表
     * @param userId 用户ID
     * @return 地址列表
     */
    List<Address> getAddressByUserId(Long userId);

    /**
     * 设置默认地址
     * @param userId 用户ID
     * @param addressId 地址ID
     * @return 是否成功
     */
    boolean setDefaultAddress(Long userId, Long addressId);

    /**
     * 获取用户默认地址
     * @param userId 用户ID
     * @return 默认地址
     */
    Address getDefaultAddress(Long userId);
}
