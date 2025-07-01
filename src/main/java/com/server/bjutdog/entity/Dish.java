package com.server.bjutdog.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 菜品实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("dish")
public class Dish {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 菜品名称
     */
    @TableField("name")
    private String name;

    /**
     * 菜品分类
     */
    @TableField("category")
    private String category;

    /**
     * 菜品价格
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 菜品图片URL
     */
    @TableField("image")
    private String image;

    /**
     * 菜品描述
     */
    @TableField("description")
    private String description;

    /**
     * 销量
     */
    @TableField("sales")
    private Integer sales;

    /**
     * 库存
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 状态：0-下架，1-上架
     */
    @TableField("status")
    private Integer status;

    /**
     * 排序
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标志
     */
    @TableLogic
    @TableField("deleted")
    private Integer deleted;
}
