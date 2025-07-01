package com.server.bjutdog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.server.bjutdog.entity.CartItem;

import java.util.List;

/**
 * 购物车服务接口
 */
public interface CartItemService extends IService<CartItem> {

    /**
     * 添加商品到购物车
     */
    void addToCart(String username, Long dishId, Integer quantity);

    /**
     * 获取用户购物车列表
     */
    List<CartItem> getUserCartItems(String username);

    /**
     * 更新购物车商品数量
     */
    void updateCartItemQuantity(Long cartItemId, Integer quantity);

    /**
     * 删除购物车商品
     */
    void removeCartItem(Long cartItemId);

    /**
     * 清空用户购物车
     */
    void clearUserCart(String username);
}
