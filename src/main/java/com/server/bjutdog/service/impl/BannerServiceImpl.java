package com.server.bjutdog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.entity.Banner;
import com.server.bjutdog.mapper.BannerMapper;
import com.server.bjutdog.service.BannerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 轮播图服务实现类
 */
@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {

    @Value("${server.port:8081}")
    private String serverPort;

    @Override
    public List<Banner> getActiveBanners() {
        QueryWrapper<Banner> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        queryWrapper.orderByAsc("sort").orderByDesc("create_time");
        List<Banner> banners = list(queryWrapper);

        // 为图片URL添加完整的访问路径
        banners.forEach(banner -> {
            if (banner.getImage() != null && !banner.getImage().startsWith("http")) {
                // 由于设置了context-path为/api，图片访问路径也需要包含/api前缀
                banner.setImage("http://169.254.101.43:" + serverPort + "/api" + banner.getImage());
            }
        });

        return banners;
    }
}
