package com.server.bjutdog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.server.bjutdog.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户数据访问层
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
