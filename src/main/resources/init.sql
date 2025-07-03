-- 校园点餐系统数据库初始化脚本
CREATE DATABASE IF NOT EXISTS bjutdog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE bjutdog;

-- 检查表是否存在，如果存在则删除（开发环境使用，生产环境请谨慎）
-- DROP TABLE IF EXISTS `address`;
-- DROP TABLE IF EXISTS `order_item`;
-- DROP TABLE IF EXISTS `order_table`;
-- DROP TABLE IF EXISTS `cart_item`;
-- DROP TABLE IF EXISTS `ad`;
-- DROP TABLE IF EXISTS `banner`;
-- DROP TABLE IF EXISTS `dish`;
-- DROP TABLE IF EXISTS `user`;

-- 用户表
CREATE TABLE IF NOT EXISTS `user` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` varchar(50) NOT NULL COMMENT '用户名',
    `password` varchar(100) NOT NULL COMMENT '密码',
    `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
    `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
    `nickname` varchar(50) DEFAULT NULL COMMENT '昵称',
    `avatar` varchar(255) DEFAULT NULL COMMENT '头像URL',
    `gender` tinyint DEFAULT 0 COMMENT '性别：0-未知，1-男，2-女',
    `address` varchar(255) DEFAULT NULL COMMENT '地址',
    `status` tinyint DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除标志',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    UNIQUE KEY `uk_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 菜品表
CREATE TABLE IF NOT EXISTS `dish` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` varchar(100) NOT NULL COMMENT '菜品名称',
    `category` varchar(50) NOT NULL COMMENT '菜品分类',
    `price` decimal(10,2) NOT NULL COMMENT '菜品价格',
    `image` varchar(255) DEFAULT NULL COMMENT '菜品图片URL',
    `description` text COMMENT '菜品描述',
    `sales` int DEFAULT 0 COMMENT '销量',
    `stock` int DEFAULT 0 COMMENT '库存',
    `status` tinyint DEFAULT 1 COMMENT '状态：0-下架，1-上架',
    `sort` int DEFAULT 0 COMMENT '排序',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除标志',
    PRIMARY KEY (`id`),
    KEY `idx_category` (`category`),
    KEY `idx_status` (`status`),
    KEY `idx_sales` (`sales`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

-- 购物车表
CREATE TABLE IF NOT EXISTS `cart_item` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` bigint NOT NULL COMMENT '用户ID',
    `dish_id` bigint NOT NULL COMMENT '菜品ID',
    `quantity` int NOT NULL DEFAULT 1 COMMENT '数量',
    `price` decimal(10,2) NOT NULL COMMENT '单价',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

-- 订单表
CREATE TABLE IF NOT EXISTS `order_table` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_no` varchar(50) NOT NULL COMMENT '订单号',
    `user_id` bigint NOT NULL COMMENT '用户ID',
    `total_amount` decimal(10,2) NOT NULL COMMENT '订单总金额',
    `status` tinyint DEFAULT 0 COMMENT '订单状态：0-待支付，1-已支付，2-配送中，3-已完成，4-已取消',
    `address` varchar(255) NOT NULL COMMENT '收货地址',
    `receiver_name` varchar(50) NOT NULL COMMENT '收货人姓名',
    `receiver_phone` varchar(20) NOT NULL COMMENT '收货人电话',
    `remark` varchar(255) DEFAULT NULL COMMENT '备注',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除标志',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 订单详情表
CREATE TABLE IF NOT EXISTS `order_item` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_id` bigint NOT NULL COMMENT '订单ID',
    `dish_id` bigint NOT NULL COMMENT '菜品ID',
    `dish_name` varchar(100) NOT NULL COMMENT '菜品名称',
    `dish_image` varchar(255) DEFAULT NULL COMMENT '菜品图片',
    `quantity` int NOT NULL COMMENT '数量',
    `price` decimal(10,2) NOT NULL COMMENT '单价',
    `amount` decimal(10,2) NOT NULL COMMENT '小计',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
    KEY `idx_order_id` (`order_id`),
    KEY `idx_dish_id` (`dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单详情表';

-- 轮播图表
CREATE TABLE IF NOT EXISTS `banner` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `title` varchar(100) NOT NULL COMMENT '标题',
    `image` varchar(255) NOT NULL COMMENT '图片URL',
    `link` varchar(255) DEFAULT NULL COMMENT '链接地址',
    `sort` int DEFAULT 0 COMMENT '排序',
    `status` tinyint DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除标志',
    PRIMARY KEY (`id`),
    KEY `idx_status` (`status`),
    KEY `idx_sort` (`sort`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='轮播图表';

-- 广告表
CREATE TABLE IF NOT EXISTS `ad` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `title` varchar(100) NOT NULL COMMENT '广告标题',
    `content` text COMMENT '广告内容',
    `image` varchar(255) DEFAULT NULL COMMENT '广告图片URL',
    `link` varchar(255) DEFAULT NULL COMMENT '链接地址',
    `start_time` datetime NOT NULL COMMENT '开始时间',
    `end_time` datetime NOT NULL COMMENT '结束时间',
    `status` tinyint DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    `sort` int DEFAULT 0 COMMENT '排序',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除标志',
    PRIMARY KEY (`id`),
    KEY `idx_status` (`status`),
    KEY `idx_time` (`start_time`, `end_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='广告表';

-- 地址表
CREATE TABLE IF NOT EXISTS `address` (
    `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `user_id` bigint NOT NULL COMMENT '用户ID',
    `consignee` varchar(50) NOT NULL COMMENT '收货人姓名',
    `phone` varchar(20) NOT NULL COMMENT '收货人手机号',
    `province` varchar(50) NOT NULL COMMENT '省',
    `city` varchar(50) NOT NULL COMMENT '市',
    `district` varchar(50) NOT NULL COMMENT '区/县',
    `detail` varchar(255) NOT NULL COMMENT '详细地址',
    `longitude` decimal(10,6) DEFAULT NULL COMMENT '经度',
    `latitude` decimal(10,6) DEFAULT NULL COMMENT '纬度',
    `is_default` tinyint DEFAULT 0 COMMENT '是否为默认地址：0-否，1-是',
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` tinyint DEFAULT 0 COMMENT '逻辑删除标志',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_is_default` (`is_default`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地址表';

-- 插入测试数据（只在表为空时插入）
-- 插入测试菜品数据
INSERT IGNORE INTO `dish` (`id`, `name`, `category`, `price`, `image`, `description`, `sales`, `stock`, `status`, `sort`) VALUES
(1, '宫保鸡丁', '川菜', 28.00, '/static/gongbao.jpg', '经典川菜，麻辣鲜香', 156, 100, 1, 1),
(2, '麻婆豆腐', '川菜', 18.00, '/static/mapo.jpg', '嫩滑豆腐配麻辣调料', 89, 100, 1, 2),
(3, '糖醋里脊', '粤菜', 32.00, '/static/tangcu.jpg', '酸甜可口的经典菜品', 234, 100, 1, 3),
(4, '红烧肉', '本帮菜', 38.00, '/static/hongshao.jpg', '肥而不腻，入口即化', 178, 100, 1, 4),
(5, '蒸蛋羹', '家常菜', 12.00, '/static/zhengdan.jpg', '嫩滑蒸蛋，营养丰富', 67, 100, 1, 5);

-- 插入轮播图数据
INSERT IGNORE INTO `banner` (`id`, `title`, `image`, `link`, `sort`, `status`) VALUES
(1, '美食节特惠', '/images/banners/banner1.png', '/dish/list?category=特价', 1, 1),
(2, '新品上市', '/images/banners/banner2.png', '/dish/list?category=新品', 2, 1),
(3, '今日推荐', '/images/banners/banner3.png', '/dish/ranking', 3, 1);

-- 插入广告数据
INSERT IGNORE INTO `ad` (`id`, `title`, `content`, `image`, `link`, `start_time`, `end_time`, `status`, `sort`) VALUES
(1, '开学季大促销', '全场菜品8折优惠，快来抢购！', '/static/ad1.jpg', '/dish/list', '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1, 1);
