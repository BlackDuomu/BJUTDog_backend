package com.server.bjutdog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.server.bjutdog.entity.OrderItem;

import java.util.List;

/**
 * 订单详情服务接口
 */
public interface OrderItemService extends IService<OrderItem> {

    /**
     * 根据订单ID获取订单详情列表
     */
    List<OrderItem> getOrderItemsByOrderId(Long orderId);
}
