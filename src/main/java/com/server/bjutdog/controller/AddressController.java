package com.server.bjutdog.controller;

import com.server.bjutdog.common.Result;
import com.server.bjutdog.entity.Address;
import com.server.bjutdog.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 地址控制器
 */
@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;

    /**
     * 获取用户地址列表
     */
    @GetMapping("/list")
    public Result<List<Address>> getAddressList(@RequestParam Long userId) {
        List<Address> addresses = addressService.getAddressByUserId(userId);
        return Result.success(addresses);
    }

    /**
     * 添加地址
     */
    @PostMapping("/add")
    public Result<String> addAddress(@RequestBody Address address) {
        // 如果是第一个地址，自动设为默认
        List<Address> existingAddresses = addressService.getAddressByUserId(address.getUserId());
        if (existingAddresses.isEmpty()) {
            address.setIsDefault(1);
        } else {
            address.setIsDefault(0);
        }

        boolean success = addressService.save(address);
        if (success) {
            return Result.success("地址添加成功");
        } else {
            return Result.error("地址添加失败");
        }
    }

    /**
     * 更新地址
     */
    @PutMapping("/update")
    public Result<String> updateAddress(@RequestBody Address address) {
        boolean success = addressService.updateById(address);
        if (success) {
            return Result.success("地址更新成功");
        } else {
            return Result.error("地址更新失败");
        }
    }

    /**
     * 删除地址
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteAddress(@PathVariable Long id) {
        boolean success = addressService.removeById(id);
        if (success) {
            return Result.success("地址删除成功");
        } else {
            return Result.error("地址删除失败");
        }
    }

    /**
     * 设置默认地址
     */
    @PutMapping("/setDefault")
    public Result<String> setDefaultAddress(@RequestParam Long userId, @RequestParam Long addressId) {
        boolean success = addressService.setDefaultAddress(userId, addressId);
        if (success) {
            return Result.success("默认地址设置成功");
        } else {
            return Result.error("默认地址设置失败");
        }
    }

    /**
     * 获取默认地址
     */
    @GetMapping("/default")
    public Result<Address> getDefaultAddress(@RequestParam Long userId) {
        Address defaultAddress = addressService.getDefaultAddress(userId);
        return Result.success(defaultAddress);
    }
}
