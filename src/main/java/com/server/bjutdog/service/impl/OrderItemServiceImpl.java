package com.server.bjutdog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.entity.OrderItem;
import com.server.bjutdog.mapper.OrderItemMapper;
import com.server.bjutdog.service.OrderItemService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 订单详情服务实现类
 */
@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem> implements OrderItemService {

    @Override
    public List<OrderItem> getOrderItemsByOrderId(Long orderId) {
        QueryWrapper<OrderItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("order_id", orderId);
        queryWrapper.orderByAsc("id");
        return list(queryWrapper);
    }
}
