package com.server.bjutdog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.bjutdog.entity.Ad;
import org.apache.ibatis.annotations.Mapper;

/**
 * 广告数据访问层
 */
@Mapper
public interface AdMapper extends BaseMapper<Ad> {
}
