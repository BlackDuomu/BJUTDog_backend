package com.server.bjutdog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.server.bjutdog.entity.Ad;

import java.util.List;

/**
 * 广告服务接口
 */
public interface AdService extends IService<Ad> {

    /**
     * 获取当前有效的广告列表
     */
    List<Ad> getActiveAds();
}
