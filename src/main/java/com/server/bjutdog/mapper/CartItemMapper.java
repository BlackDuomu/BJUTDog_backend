package com.server.bjutdog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.bjutdog.entity.CartItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 购物车数据访问层
 */
@Mapper
public interface CartItemMapper extends BaseMapper<CartItem> {
}
