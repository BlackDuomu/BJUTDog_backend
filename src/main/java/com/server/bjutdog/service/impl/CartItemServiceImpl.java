package com.server.bjutdog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.entity.CartItem;
import com.server.bjutdog.entity.Dish;
import com.server.bjutdog.entity.User;
import com.server.bjutdog.mapper.CartItemMapper;
import com.server.bjutdog.service.CartItemService;
import com.server.bjutdog.service.DishService;
import com.server.bjutdog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 购物车服务实现类
 */
@Service
public class CartItemServiceImpl extends ServiceImpl<CartItemMapper, CartItem> implements CartItemService {

    @Autowired
    private UserService userService;

    @Autowired
    private DishService dishService;

    @Override
    public void addToCart(String username, Long dishId, Integer quantity) {
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        Dish dish = dishService.getById(dishId);
        if (dish == null) {
            throw new RuntimeException("菜品不存在");
        }

        if (dish.getStatus() == 0) {
            throw new RuntimeException("菜品已下架");
        }

        if (dish.getStock() < quantity) {
            throw new RuntimeException("库存不足");
        }

        // 检查购物车中是否已存在该菜品
        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", user.getId())
                   .eq("dish_id", dishId);
        CartItem existItem = getOne(queryWrapper);

        if (existItem != null) {
            // 如果已存在，更新数量
            existItem.setQuantity(existItem.getQuantity() + quantity);
            updateById(existItem);
        } else {
            // 如果不存在，创建新的购物车项
            CartItem cartItem = new CartItem();
            cartItem.setUserId(user.getId());
            cartItem.setDishId(dishId);
            cartItem.setQuantity(quantity);
            cartItem.setPrice(dish.getPrice());
            save(cartItem);
        }
    }

    @Override
    public List<CartItem> getUserCartItems(String username) {
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", user.getId());
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public void updateCartItemQuantity(Long cartItemId, Integer quantity) {
        CartItem cartItem = getById(cartItemId);
        if (cartItem == null) {
            throw new RuntimeException("购物车项不存在");
        }

        if (quantity <= 0) {
            removeById(cartItemId);
        } else {
            cartItem.setQuantity(quantity);
            updateById(cartItem);
        }
    }

    @Override
    public void removeCartItem(Long cartItemId) {
        removeById(cartItemId);
    }

    @Override
    public void clearUserCart(String username) {
        User user = userService.getUserByUsername(username);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        QueryWrapper<CartItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", user.getId());
        remove(queryWrapper);
    }
}
