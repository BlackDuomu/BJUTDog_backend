package com.server.bjutdog.controller;

import com.server.bjutdog.common.Result;
import com.server.bjutdog.entity.Ad;
import com.server.bjutdog.service.AdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 广告控制器
 */
@RestController
@RequestMapping("/ad")
public class AdController {

    @Autowired
    private AdService adService;

    /**
     * 获取当前有效的广告列表
     */
    @GetMapping("/list")
    public Result<List<Ad>> getAdList() {
        List<Ad> ads = adService.getActiveAds();
        return Result.success(ads);
    }
}
