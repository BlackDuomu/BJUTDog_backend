package com.server.bjutdog.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.server.bjutdog.common.Result;
import com.server.bjutdog.entity.Dish;
import com.server.bjutdog.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜品控制器
 */
@RestController
@RequestMapping("/dish")
public class DishController {

    @Autowired
    private DishService dishService;

    /**
     * 分页查询菜品
     */
    @GetMapping("/page")
    public Result<IPage<Dish>> getDishPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String sortBy) {

        IPage<Dish> dishPage = dishService.getDishPage(page, size, category, sortBy);
        return Result.success(dishPage);
    }

    /**
     * 获取菜品列表
     */
    @GetMapping("/list")
    public Result<List<Dish>> getDishList(@RequestParam(required = false) String category) {
        List<Dish> dishes = dishService.getDishByCategory(category);
        return Result.success(dishes);
    }

    /**
     * 根据ID获取菜品详情
     */
    @GetMapping("/{id}")
    public Result<Dish> getDishById(@PathVariable String id) {
        try {
            Long dishId = Long.parseLong(id);
            Dish dish = dishService.getById(dishId);
            if (dish == null) {
                return Result.error("菜品不存在");
            }
            return Result.success(dish);
        } catch (NumberFormatException e) {
            return Result.error("无效的菜品ID");
        }
    }

    /**
     * 获取销量排行榜
     */
    @GetMapping("/ranking")
    public Result<List<Dish>> getSalesRanking(@RequestParam(defaultValue = "10") int limit) {
        List<Dish> ranking = dishService.getSalesRanking(limit);
        return Result.success(ranking);
    }

    /**
     * 获取推荐菜品
     */
    @GetMapping("/recommend")
    public Result<List<Dish>> getRecommendDishes() {
        List<Dish> recommendDishes = dishService.getRecommendDishes();
        return Result.success(recommendDishes);
    }
}
