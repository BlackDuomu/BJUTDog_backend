package com.server.bjutdog.controller;

import com.server.bjutdog.common.Result;
import com.server.bjutdog.entity.Order;
import com.server.bjutdog.entity.OrderItem;
import com.server.bjutdog.service.OrderItemService;
import com.server.bjutdog.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单控制器
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderItemService orderItemService;

    /**
     * 创建订单
     */
    @PostMapping("/create")
    public Result<Map<String, Object>> createOrder(@RequestBody Map<String, String> params, HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        String address = params.get("address");
        String receiverName = params.get("receiverName");
        String receiverPhone = params.get("receiverPhone");
        String remark = params.get("remark");

        if (address == null || address.trim().isEmpty()) {
            return Result.error("收货地址不能为空");
        }
        if (receiverName == null || receiverName.trim().isEmpty()) {
            return Result.error("收货人姓名不能为空");
        }
        if (receiverPhone == null || receiverPhone.trim().isEmpty()) {
            return Result.error("收货人电话不能为空");
        }

        Map<String, Object> orderResult = orderService.createOrder(username, address, receiverName, receiverPhone, remark);
        return Result.success("订单创建成功", orderResult);
    }

    /**
     * 获取用户订单列表
     */
    @GetMapping("/list")
    public Result<List<Order>> getUserOrders(HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        List<Order> orders = orderService.getUserOrders(username);
        return Result.success(orders);
    }

    /**
     * 获取订单详情
     */
    @GetMapping("/{orderId}")
    public Result<Map<String, Object>> getOrderDetail(@PathVariable Long orderId) {
        Order order = orderService.getOrderDetail(orderId);
        if (order == null) {
            return Result.error("订单不存在");
        }

        List<OrderItem> orderItems = orderItemService.getOrderItemsByOrderId(orderId);

        Map<String, Object> result = new HashMap<>();
        result.put("order", order);
        result.put("orderItems", orderItems);

        return Result.success(result);
    }

    /**
     * 更新订单状态
     */
    @PutMapping("/status")
    public Result<String> updateOrderStatus(@RequestBody Map<String, Object> params) {
        Long orderId = Long.valueOf(params.get("orderId").toString());
        Integer status = Integer.valueOf(params.get("status").toString());

        orderService.updateOrderStatus(orderId, status);
        return Result.success("状态更新成功");
    }
}
