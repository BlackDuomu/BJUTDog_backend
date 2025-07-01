package com.server.bjutdog.controller;

import com.server.bjutdog.common.Result;
import com.server.bjutdog.entity.CartItem;
import com.server.bjutdog.service.CartItemService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 购物车控制器
 */
@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartItemService cartItemService;

    /**
     * 添加商品到购物车
     */
    @PostMapping("/add")
    public Result<String> addToCart(@RequestBody Map<String, Object> params, HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        Long dishId = Long.valueOf(params.get("dishId").toString());
        Integer quantity = Integer.valueOf(params.get("quantity").toString());

        cartItemService.addToCart(username, dishId, quantity);
        return Result.success("添加成功");
    }

    /**
     * 获取购物车列表
     */
    @GetMapping("/list")
    public Result<List<CartItem>> getCartItems(HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        List<CartItem> cartItems = cartItemService.getUserCartItems(username);
        return Result.success(cartItems);
    }

    /**
     * 更新购物车商品数量
     */
    @PutMapping("/update")
    public Result<String> updateCartItem(@RequestBody Map<String, Object> params) {
        Long cartItemId = Long.valueOf(params.get("cartItemId").toString());
        Integer quantity = Integer.valueOf(params.get("quantity").toString());

        cartItemService.updateCartItemQuantity(cartItemId, quantity);
        return Result.success("更新成功");
    }

    /**
     * 删除购物车商品
     */
    @DeleteMapping("/{cartItemId}")
    public Result<String> removeCartItem(@PathVariable Long cartItemId) {
        cartItemService.removeCartItem(cartItemId);
        return Result.success("删除成功");
    }

    /**
     * 清空购物车
     */
    @DeleteMapping("/clear")
    public Result<String> clearCart(HttpServletRequest request) {
        String username = (String) request.getAttribute("username");
        cartItemService.clearUserCart(username);
        return Result.success("清空成功");
    }
}
