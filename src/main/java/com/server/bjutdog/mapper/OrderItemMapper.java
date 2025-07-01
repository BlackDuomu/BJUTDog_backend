package com.server.bjutdog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.bjutdog.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单详情数据访问层
 */
@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {
}
