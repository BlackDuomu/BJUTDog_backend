package com.server.bjutdog.service.impl;

import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.entity.*;
import com.server.bjutdog.mapper.OrderMapper;
import com.server.bjutdog.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单服务实现类
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private UserService userService;

    @Autowired
    private CartItemService cartItemService;

    @Autowired
    private DishService dishService;

    @Autowired
    private OrderItemService orderItemService;

    @Override
    @Transactional
    public Map<String, Object> createOrder(String username, String address, String receiverName, String receiverPhone, String remark) {
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 获取用户购物车
        List<CartItem> cartItems = cartItemService.getUserCartItems(username);
        if (cartItems.isEmpty()) {
            throw new RuntimeException("购物车为空");
        }

        // 生成订单号
        String orderNo = IdUtil.getSnowflakeNextIdStr();

        // 计算总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (CartItem cartItem : cartItems) {
            Dish dish = dishService.getById(cartItem.getDishId());
            if (dish == null || dish.getStatus() == 0) {
                throw new RuntimeException("菜品 " + cartItem.getDishId() + " 不存在或已下架");
            }
            if (dish.getStock() < cartItem.getQuantity()) {
                throw new RuntimeException("菜品 " + dish.getName() + " 库存不足");
            }
            BigDecimal itemAmount = cartItem.getPrice().multiply(new BigDecimal(cartItem.getQuantity()));
            totalAmount = totalAmount.add(itemAmount);
        }

        // 创建订单
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(user.getId());
        order.setTotalAmount(totalAmount);
        order.setStatus(0); // 待支付
        order.setAddress(address);
        order.setReceiverName(receiverName);
        order.setReceiverPhone(receiverPhone);
        order.setRemark(remark);
        save(order);

        // 创建订单详情
        for (CartItem cartItem : cartItems) {
            Dish dish = dishService.getById(cartItem.getDishId());

            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setDishId(cartItem.getDishId());
            orderItem.setDishName(dish.getName());
            orderItem.setDishImage(dish.getImage());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice());
            orderItem.setAmount(cartItem.getPrice().multiply(new BigDecimal(cartItem.getQuantity())));
            orderItemService.save(orderItem);

            // 更新菜品销量和库存
            dish.setSales(dish.getSales() + cartItem.getQuantity());
            dish.setStock(dish.getStock() - cartItem.getQuantity());
            dishService.updateById(dish);
        }

        // 清空购物车
        cartItemService.clearUserCart(username);

        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("orderId", order.getId());
        result.put("orderNo", orderNo);
        result.put("totalAmount", totalAmount);
        return result;
    }

    @Override
    public List<Order> getUserOrders(String username) {
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", user.getId());
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public Order getOrderDetail(Long orderId) {
        return getById(orderId);
    }

    @Override
    public void updateOrderStatus(Long orderId, Integer status) {
        Order order = getById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }
        order.setStatus(status);
        updateById(order);
    }
}
