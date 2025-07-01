package com.server.bjutdog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.bjutdog.entity.Dish;
import org.apache.ibatis.annotations.Mapper;

/**
 * 菜品数据访问层
 */
@Mapper
public interface DishMapper extends BaseMapper<Dish> {
}
