-- =============================================
-- RedDreamStudy 数据库初始化脚本
-- red_tourism_db, utf8mb4
-- =============================================

CREATE DATABASE IF NOT EXISTS red_tourism_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE red_tourism_db;

-- 1. 用户表
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码(BCrypt加密)',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    `avatar` VARCHAR(500) DEFAULT NULL COMMENT '头像',
    `identity_type` VARCHAR(30) DEFAULT 'PERSONAL' COMMENT '身份类型:PERSONAL/STUDY/PARTY/ADMIN/VENUE_ADMIN',
    `red_preference` VARCHAR(500) DEFAULT NULL COMMENT '红色出行偏好',
    `login_port` VARCHAR(20) DEFAULT NULL COMMENT '登录端口:APP/MINI/PC',
    `location` VARCHAR(200) DEFAULT NULL COMMENT '地理位置',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 红色场馆表
DROP TABLE IF EXISTS `red_site`;
CREATE TABLE `red_site` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `site_name` VARCHAR(200) NOT NULL COMMENT '场馆名称',
    `category` VARCHAR(50) DEFAULT NULL COMMENT '分类:革命旧址/红色纪念馆/红色乡村/党史展馆',
    `ticket_price` DECIMAL(10,2) DEFAULT 0.00 COMMENT '票价',
    `address` VARCHAR(500) DEFAULT NULL COMMENT '地址',
    `open_time` VARCHAR(200) DEFAULT NULL COMMENT '开放时间',
    `limit_people` INT DEFAULT 0 COMMENT '限流人数',
    `guide_service` VARCHAR(200) DEFAULT NULL COMMENT '讲解服务',
    `longitude` DOUBLE DEFAULT NULL COMMENT '经度',
    `latitude` DOUBLE DEFAULT NULL COMMENT '纬度',
    `intro` TEXT COMMENT '场馆简介',
    `cover_image` VARCHAR(500) DEFAULT NULL COMMENT '封面图',
    `status` TINYINT DEFAULT 1 COMMENT '状态:1上架/0下架',
    `recommend_weight` INT DEFAULT 0 COMMENT '推荐权重',
    `view_count` INT DEFAULT 0 COMMENT '浏览量',
    `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='红色场馆表';

-- 3. 团队报备表
DROP TABLE IF EXISTS `team_apply`;
CREATE TABLE `team_apply` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `unit_name` VARCHAR(200) NOT NULL COMMENT '单位名称',
    `people_count` INT NOT NULL COMMENT '人数',
    `visit_date` DATE NOT NULL COMMENT '到访日期',
    `leader_name` VARCHAR(50) NOT NULL COMMENT '带队人',
    `leader_phone` VARCHAR(20) NOT NULL COMMENT '带队人电话',
    `site_id` BIGINT NOT NULL COMMENT '预约场馆ID',
    `apply_type` VARCHAR(30) DEFAULT 'STUDY' COMMENT '类型:STUDY/PARTY',
    `status` VARCHAR(20) DEFAULT 'PENDING' COMMENT '状态:PENDING/APPROVED/REJECTED',
    `verify_code` VARCHAR(20) DEFAULT NULL COMMENT '核销码',
    `qualification_file` VARCHAR(500) DEFAULT NULL COMMENT '资质文件',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='团队报备表';

-- 4. 用户研学行为表
DROP TABLE IF EXISTS `user_red_behavior`;
CREATE TABLE `user_red_behavior` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `site_id` BIGINT NOT NULL COMMENT '场馆ID',
    `behavior_type` VARCHAR(30) NOT NULL COMMENT '行为类型:VIEW/BOOKMARK/VISIT/READ',
    `score` INT DEFAULT 1 COMMENT '行为分值',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX `idx_user_id` (`user_id`),
    INDEX `idx_site_id` (`site_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户研学行为表';

-- 5. 预约订单表
DROP TABLE IF EXISTS `red_order`;
CREATE TABLE `red_order` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `order_no` VARCHAR(50) NOT NULL UNIQUE COMMENT '订单编号',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `site_id` BIGINT NOT NULL COMMENT '场馆ID',
    `order_type` VARCHAR(30) DEFAULT 'TICKET' COMMENT '类型:TICKET/TEAM/CREATIVE',
    `amount` DECIMAL(10,2) DEFAULT 0.00 COMMENT '金额',
    `pay_method` VARCHAR(20) DEFAULT NULL COMMENT '支付方式:WECHAT/ALIPAY',
    `pay_status` VARCHAR(20) DEFAULT 'UNPAID' COMMENT '支付状态:UNPAID/PAID/REFUND',
    `verify_status` VARCHAR(20) DEFAULT 'UNVERIFIED' COMMENT '核销状态',
    `refund_status` VARCHAR(20) DEFAULT NULL,
    `visit_date` DATE DEFAULT NULL COMMENT '到访日期',
    `port` VARCHAR(20) DEFAULT 'APP' COMMENT '下单端口',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约订单表';

-- 6. 研学感悟表
DROP TABLE IF EXISTS `red_diary`;
CREATE TABLE `red_diary` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `site_id` BIGINT DEFAULT NULL COMMENT '场馆ID',
    `content` TEXT NOT NULL COMMENT '内容',
    `images` TEXT DEFAULT NULL COMMENT '图片JSON数组',
    `like_count` INT DEFAULT 0 COMMENT '点赞数',
    `status` VARCHAR(20) DEFAULT 'PENDING' COMMENT '审核状态:PENDING/APPROVED/REJECTED',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='研学感悟表';

-- 7. 推荐权重表
DROP TABLE IF EXISTS `red_recommend_weight`;
CREATE TABLE `red_recommend_weight` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `site_id` BIGINT NOT NULL COMMENT '场馆ID',
    `manual_weight` INT DEFAULT 0 COMMENT '手动权重',
    `algo_weight` INT DEFAULT 0 COMMENT '算法权重',
    `final_weight` INT DEFAULT 0 COMMENT '最终权重',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE INDEX `idx_site_id` (`site_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='推荐权重表';

-- 8. 党史知识库
DROP TABLE IF EXISTS `red_history`;
CREATE TABLE `red_history` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(200) NOT NULL COMMENT '标题',
    `category` VARCHAR(50) DEFAULT NULL COMMENT '分类',
    `content` LONGTEXT NOT NULL COMMENT '内容',
    `cover_image` VARCHAR(500) DEFAULT NULL COMMENT '封面图',
    `memorial_date` DATE DEFAULT NULL COMMENT '纪念日',
    `view_count` INT DEFAULT 0 COMMENT '浏览量',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='党史知识库';

-- 9. 红色打卡表
DROP TABLE IF EXISTS `red_checkin`;
CREATE TABLE `red_checkin` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `site_id` BIGINT NOT NULL,
    `longitude` DOUBLE DEFAULT NULL,
    `latitude` DOUBLE DEFAULT NULL,
    `stamp_name` VARCHAR(100) DEFAULT NULL COMMENT '印章名称',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='红色打卡表';

-- 10. 研学证书表
DROP TABLE IF EXISTS `red_certificate`;
CREATE TABLE `red_certificate` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `cert_type` VARCHAR(30) DEFAULT 'STUDY' COMMENT '类型:STUDY/PARTY/VISIT',
    `cert_no` VARCHAR(50) DEFAULT NULL COMMENT '证书编号',
    `cert_url` VARCHAR(500) DEFAULT NULL COMMENT '证书图片URL',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='研学证书表';

-- 11. 研学线路表
DROP TABLE IF EXISTS `red_study_route`;
CREATE TABLE `red_study_route` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `route_name` VARCHAR(200) NOT NULL COMMENT '线路名称',
    `route_type` VARCHAR(30) DEFAULT NULL COMMENT '类型:STUDY/PARTY/PERSONAL',
    `site_ids` VARCHAR(500) DEFAULT NULL COMMENT '场馆ID列表(逗号分隔)',
    `days` INT DEFAULT 1 COMMENT '天数',
    `description` TEXT COMMENT '描述',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='研学线路表';

-- 12. 红色文创表
DROP TABLE IF EXISTS `red_creative`;
CREATE TABLE `red_creative` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `product_name` VARCHAR(200) NOT NULL COMMENT '商品名',
    `category` VARCHAR(50) DEFAULT NULL,
    `price` DECIMAL(10,2) DEFAULT 0.00,
    `stock` INT DEFAULT 0,
    `image` VARCHAR(500) DEFAULT NULL,
    `description` TEXT,
    `status` TINYINT DEFAULT 1 COMMENT '1上架/0下架',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='红色文创表';

-- 13. 红色公告表
DROP TABLE IF EXISTS `red_bulletin`;
CREATE TABLE `red_bulletin` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(200) NOT NULL,
    `content` TEXT NOT NULL,
    `status` TINYINT DEFAULT 1 COMMENT '1发布/0下架',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='红色公告表';

-- 14. 红色轮播图表
DROP TABLE IF EXISTS `red_banner`;
CREATE TABLE `red_banner` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(200) NOT NULL,
    `image_url` VARCHAR(500) NOT NULL,
    `link_url` VARCHAR(500) DEFAULT NULL,
    `sort_order` INT DEFAULT 0,
    `status` TINYINT DEFAULT 1,
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='红色轮播图表';

-- 15. 红色评论表
DROP TABLE IF EXISTS `red_comment`;
CREATE TABLE `red_comment` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `site_id` BIGINT NOT NULL,
    `content` TEXT NOT NULL,
    `rating` INT DEFAULT 5 COMMENT '评分1-5',
    `status` VARCHAR(20) DEFAULT 'PENDING' COMMENT '审核状态',
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='红色评论表';

-- 16. 党史答题表
DROP TABLE IF EXISTS `red_quiz`;
CREATE TABLE `red_quiz` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `question` TEXT NOT NULL COMMENT '题目',
    `option_a` VARCHAR(500) NOT NULL,
    `option_b` VARCHAR(500) NOT NULL,
    `option_c` VARCHAR(500) DEFAULT NULL,
    `option_d` VARCHAR(500) DEFAULT NULL,
    `answer` VARCHAR(2) NOT NULL COMMENT '正确答案:A/B/C/D',
    `category` VARCHAR(50) DEFAULT NULL,
    `deleted` TINYINT DEFAULT 0,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='党史答题表';

-- 17. 操作日志表
DROP TABLE IF EXISTS `sys_operation_log`;
CREATE TABLE `sys_operation_log` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT DEFAULT NULL,
    `username` VARCHAR(50) DEFAULT NULL,
    `operation` VARCHAR(200) DEFAULT NULL COMMENT '操作名称',
    `method` VARCHAR(500) DEFAULT NULL COMMENT '请求方法',
    `params` TEXT DEFAULT NULL COMMENT '请求参数',
    `ip` VARCHAR(50) DEFAULT NULL,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- 18. 系统配置表
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `config_key` VARCHAR(100) NOT NULL UNIQUE COMMENT '配置键',
    `config_value` TEXT COMMENT '配置值',
    `description` VARCHAR(200) DEFAULT NULL COMMENT '说明',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统配置表';

-- 19. 用户收藏表
DROP TABLE IF EXISTS `user_red_collect`;
CREATE TABLE `user_red_collect` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `site_id` BIGINT NOT NULL,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户收藏表';

-- 20. 消息通知表
DROP TABLE IF EXISTS `red_notification`;
CREATE TABLE `red_notification` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `user_id` BIGINT NOT NULL,
    `title` VARCHAR(200) NOT NULL,
    `content` TEXT,
    `is_read` TINYINT DEFAULT 0 COMMENT '0未读/1已读',
    `type` VARCHAR(30) DEFAULT NULL COMMENT '类型:SYSTEM/PARTY/STUDY',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='消息通知表';

-- ===== 测试数据 =====
-- 管理员账号 admin / admin123
INSERT INTO `user` (`username`, `password`, `nickname`, `identity_type`, `phone`) VALUES
('admin', '$2b$12$nkWzRVn.6zeuUCMsE4elnu78I.cVTCUkAzvav1M14BeDvO44yt3X.', '超级管理员', 'ADMIN', '13800000000');

-- 示例场馆数据
INSERT INTO `red_site` (`site_name`, `category`, `ticket_price`, `address`, `open_time`, `limit_people`, `longitude`, `latitude`, `intro`, `recommend_weight`, `status`) VALUES
('延安革命纪念馆', '革命旧址', 0.00, '陕西省延安市宝塔区', '09:00-17:00', 5000, 109.494, 36.585, '延安革命纪念馆是全国爱国主义教育示范基地', 100, 1),
('井冈山革命博物馆', '革命旧址', 0.00, '江西省吉安市井冈山市', '08:30-17:00', 3000, 114.289, 26.748, '井冈山是中国革命的摇篮', 95, 1),
('西柏坡纪念馆', '红色纪念馆', 0.00, '河北省石家庄市平山县', '09:00-16:30', 4000, 114.013, 38.313, '新中国从这里走来', 90, 1),
('南湖革命纪念馆', '红色纪念馆', 0.00, '浙江省嘉兴市南湖区', '08:30-17:00', 3000, 120.764, 30.757, '红船精神起航地', 85, 1),
('遵义会议会址', '党史展馆', 0.00, '贵州省遵义市红花岗区', '08:30-17:00', 2000, 106.927, 27.693, '遵义会议是党的历史上生死攸关的转折点', 88, 1),
('古田会议纪念馆', '党史展馆', 0.00, '福建省龙岩市上杭县', '08:00-17:30', 2000, 116.829, 25.215, '思想建党、政治建军原则确立地', 80, 1),
('韶山毛泽东故居', '红色乡村', 0.00, '湖南省湘潭市韶山市', '08:00-17:30', 6000, 112.528, 27.915, '伟人故里，红色圣地', 98, 1),
('瑞金共和国摇篮', '红色乡村', 0.00, '江西省赣州市瑞金市', '08:30-17:00', 4000, 116.027, 25.886, '共和国摇篮，红色故都', 82, 1);

-- 示例党史知识
INSERT INTO `red_history` (`title`, `category`, `content`, `memorial_date`, `view_count`) VALUES
('中国共产党成立', '党史知识点', '1921年7月23日，中国共产党第一次全国代表大会在上海召开，标志着中国共产党的正式成立。这是中国历史上开天辟地的大事变。', '1921-07-23', 0),
('井冈山革命根据地创建', '革命故事', '1927年10月，毛泽东率领秋收起义部队到达井冈山，创建了中国第一个农村革命根据地，开辟了农村包围城市、武装夺取政权的正确道路。', '1927-10-01', 0),
('遵义会议', '党史知识点', '1935年1月，中共中央在遵义召开政治局扩大会议，确立了毛泽东在红军和中共中央的领导地位，在极其危急的情况下挽救了党、红军和中国革命。', '1935-01-15', 0),
('延安精神', '党史知识点', '延安精神是中国共产党在延安时期培育的伟大时代精神，核心内容是：坚定正确的政治方向，解放思想、实事求是的思想路线，全心全意为人民服务的根本宗旨，自力更生、艰苦奋斗的创业精神。', NULL, 0);

-- 示例党史答题
INSERT INTO `red_quiz` (`question`, `option_a`, `option_b`, `option_c`, `option_d`, `answer`, `category`) VALUES
('中国共产党成立的时间是？', '1920年', '1921年', '1922年', '1923年', 'B', '党史'),
('遵义会议的召开时间是？', '1934年', '1935年', '1936年', '1937年', 'B', '党史'),
('"枪杆子里出政权"是谁提出的？', '周恩来', '朱德', '毛泽东', '刘少奇', 'C', '党史'),
('中国革命的摇篮是？', '延安', '井冈山', '西柏坡', '遵义', 'B', '党史'),
('新中国的第一面五星红旗升起于何时？', '1949年9月1日', '1949年10月1日', '1950年1月1日', '1949年12月1日', 'B', '党史'),
('红船精神的诞生地是？', '上海', '南京', '嘉兴南湖', '杭州', 'C', '党史'),
('红军长征的起止时间是？', '1933年-1935年', '1934年-1936年', '1934年-1937年', '1935年-1938年', 'B', '党史'),
('延安整风运动的主要内容不包括？', '反对主观主义', '反对宗派主义', '反对官僚主义', '反对党八股', 'C', '党史');

-- 示例公告
INSERT INTO `red_bulletin` (`title`, `content`, `status`) VALUES
('关于"薪火赓续"红色研学活动通知', '为深入开展爱国主义教育，传承红色基因，本系统正式启动"薪火赓续·红色初心筑梦"研学活动，欢迎广大师生和单位积极报名参与。', 1);
