package com.server.bjutdog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.server.bjutdog.entity.Order;

import java.util.List;
import java.util.Map;

/**
 * 订单服务接口
 */
public interface OrderService extends IService<Order> {

    /**
     * 创建订单
     */
    Map<String, Object> createOrder(String username, String address, String receiverName, String receiverPhone, String remark);

    /**
     * 获取用户订单列表
     */
    List<Order> getUserOrders(String username);

    /**
     * 获取订单详情
     */
    Order getOrderDetail(Long orderId);

    /**
     * 更新订单状态
     */
    void updateOrderStatus(Long orderId, Integer status);
}
