package com.server.bjutdog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.entity.Ad;
import com.server.bjutdog.mapper.AdMapper;
import com.server.bjutdog.service.AdService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 广告服务实现类
 */
@Service
public class AdServiceImpl extends ServiceImpl<AdMapper, Ad> implements AdService {

    @Override
    public List<Ad> getActiveAds() {
        QueryWrapper<Ad> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        queryWrapper.le("start_time", LocalDateTime.now());
        queryWrapper.ge("end_time", LocalDateTime.now());
        queryWrapper.orderByAsc("sort").orderByDesc("create_time");
        return list(queryWrapper);
    }
}
