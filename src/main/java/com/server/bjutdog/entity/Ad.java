package com.server.bjutdog.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 广告实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ad")
public class Ad {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 广告标题
     */
    @TableField("title")
    private String title;

    /**
     * 广告内容
     */
    @TableField("content")
    private String content;

    /**
     * 广告图片URL
     */
    @TableField("image")
    private String image;

    /**
     * 链接地址
     */
    @TableField("link")
    private String link;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @TableField("end_time")
    private LocalDateTime endTime;

    /**
     * 状态：0-禁用，1-启用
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
