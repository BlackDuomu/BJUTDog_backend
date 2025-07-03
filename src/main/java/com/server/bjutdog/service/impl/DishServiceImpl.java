package com.server.bjutdog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.server.bjutdog.entity.Dish;
import com.server.bjutdog.mapper.DishMapper;
import com.server.bjutdog.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 菜品服务实现类
 */
@Service
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish> implements DishService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String SALES_RANKING_KEY = "dish:sales:ranking";

    @Override
    public IPage<Dish> getDishPage(int page, int size, String category, String sortBy) {
        Page<Dish> pageInfo = new Page<>(page, size);
        QueryWrapper<Dish> queryWrapper = new QueryWrapper<>();

        // 只查询上架的菜品
        queryWrapper.eq("status", 1);

        // 根据分类筛选
        if (StringUtils.hasText(category)) {
            queryWrapper.eq("category", category);
        }

        // 排序
        if ("sales".equals(sortBy)) {
            queryWrapper.orderByDesc("sales");
        } else if ("price_asc".equals(sortBy)) {
            queryWrapper.orderByAsc("price");
        } else if ("price_desc".equals(sortBy)) {
            queryWrapper.orderByDesc("price");
        } else {
            queryWrapper.orderByAsc("sort").orderByDesc("create_time");
        }

        return page(pageInfo, queryWrapper);
    }

    @Override
    public List<Dish> getDishByCategory(String category) {
        QueryWrapper<Dish> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        if (StringUtils.hasText(category)) {
            queryWrapper.eq("category", category);
        }
        queryWrapper.orderByAsc("sort").orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Dish> getSalesRanking(int limit) {
        String key = SALES_RANKING_KEY + ":" + limit;

        // 先从Redis缓存中获取
        List<Dish> ranking = (List<Dish>) redisTemplate.opsForValue().get(key);
        if (ranking != null) {
            return ranking;
        }

        // 缓存中没有，从数据库查询
        QueryWrapper<Dish> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("sales");
        queryWrapper.last("LIMIT " + limit);

        ranking = list(queryWrapper);

        // 存入Redis缓存，过期时间10分钟
        redisTemplate.opsForValue().set(key, ranking, 10, TimeUnit.MINUTES);

        return ranking;
    }

    @Override
    public void updateDishSales(Long dishId, Integer quantity) {
        Dish dish = getById(dishId);
        if (dish != null) {
            dish.setSales(dish.getSales() + quantity);
            updateById(dish);

            // 清除销量排行榜缓存
            redisTemplate.delete(SALES_RANKING_KEY + ":*");
        }
    }

    @Override
    public List<Dish> getRecommendDishes() {
        // 推荐菜品逻辑：返回销量前10的菜品
        return getSalesRanking(10);
    }
}
