package com.server.bjutdog.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.server.bjutdog.entity.Dish;

import java.util.List;

/**
 * 菜品服务接口
 */
public interface DishService extends IService<Dish> {

    /**
     * 分页查询菜品
     */
    IPage<Dish> getDishPage(int page, int size, String category, String sortBy);

    /**
     * 根据分类获取菜品列表
     */
    List<Dish> getDishByCategory(String category);

    /**
     * 获取销量排行榜
     */
    List<Dish> getSalesRanking(int limit);

    /**
     * 获取推荐菜品
     */
    List<Dish> getRecommendDishes();

    /**
     * 更新菜品销量
     */
    void updateDishSales(Long dishId, Integer quantity);
}
