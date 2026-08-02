-- ================================================
-- 博客模块数据库表结构
-- 用于 yudao-cloud 博客系统
-- ================================================

-- 1. 博客文章表
CREATE TABLE `blog_article` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '作者用户ID',
  `user_nickname` varchar(64) NOT NULL DEFAULT '' COMMENT '作者昵称',
  `category_id` bigint DEFAULT NULL COMMENT '分类ID',
  `title` varchar(200) NOT NULL DEFAULT '' COMMENT '文章标题',
  `summary` varchar(500) DEFAULT NULL COMMENT '文章摘要',
  `content` longtext NOT NULL COMMENT '文章内容(富文本)',
  `cover_url` varchar(500) DEFAULT NULL COMMENT '封面图片URL',
  `is_published` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否发布(0-草稿 1-已发布)',
  `is_public` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否公开(0-私密 1-公开)',
  `view_count` int NOT NULL DEFAULT '0' COMMENT '浏览数',
  `like_count` int NOT NULL DEFAULT '0' COMMENT '点赞数',
  `comment_count` int NOT NULL DEFAULT '0' COMMENT '评论数',
  `share_count` int NOT NULL DEFAULT '0' COMMENT '分享数',
  `tags` varchar(500) DEFAULT NULL COMMENT '标签,多个用逗号分隔',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_category_id` (`category_id`),
  KEY `idx_is_published` (`is_published`),
  KEY `idx_is_public` (`is_public`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='博客文章表';

-- 2. 博客分类表
CREATE TABLE `blog_category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` varchar(50) NOT NULL DEFAULT '' COMMENT '分类名称',
  `description` varchar(200) DEFAULT NULL COMMENT '分类描述',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态(0-禁用 1-正常)',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='博客分类表';

-- 3. 博客标签表
CREATE TABLE `blog_tag` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '标签ID',
  `name` varchar(50) NOT NULL DEFAULT '' COMMENT '标签名称',
  `article_count` int NOT NULL DEFAULT '0' COMMENT '文章数量',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='博客标签表';

-- 4. 博客评论表
CREATE TABLE `blog_comment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '评论用户ID',
  `user_nickname` varchar(64) NOT NULL DEFAULT '' COMMENT '评论用户昵称',
  `user_avatar` varchar(500) DEFAULT NULL COMMENT '评论用户头像',
  `parent_id` bigint DEFAULT NULL COMMENT '父评论ID(用于回复)',
  `content` varchar(1000) NOT NULL DEFAULT '' COMMENT '评论内容',
  `like_count` int NOT NULL DEFAULT '0' COMMENT '点赞数',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态(0-审核不通过 1-正常)',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  KEY `idx_article_id` (`article_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='博客评论表';

-- 5. 博客点赞表
CREATE TABLE `blog_like` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '点赞ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `comment_id` bigint DEFAULT NULL COMMENT '评论ID(可为文章点赞)',
  `user_id` bigint NOT NULL COMMENT '点赞用户ID',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '点赞时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_article_user` (`article_id`, `user_id`),
  UNIQUE KEY `uk_comment_user` (`comment_id`, `user_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='博客点赞表';

-- 6. 博客分享记录表
CREATE TABLE `blog_share` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分享ID',
  `article_id` bigint NOT NULL COMMENT '文章ID',
  `user_id` bigint NOT NULL COMMENT '分享用户ID',
  `share_platform` varchar(20) DEFAULT NULL COMMENT '分享平台(wx-微信,wb-微博,qq-QQ,link-链接)',
  `share_url` varchar(500) DEFAULT NULL COMMENT '分享链接',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '分享时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  KEY `idx_article_id` (`article_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='博客分享记录表';

-- 7. 用户博客空间表(关联用户等级和博客空间)
CREATE TABLE `blog_user_space` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '空间ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `space_name` varchar(100) NOT NULL DEFAULT '' COMMENT '空间名称(可自定义)',
  `space_intro` varchar(500) DEFAULT NULL COMMENT '空间简介',
  `space_avatar` varchar(500) DEFAULT NULL COMMENT '空间头像',
  `min_level` int NOT NULL DEFAULT '0' COMMENT '最低会员等级要求',
  `max_articles` int NOT NULL DEFAULT '10' COMMENT '最大文章数(-1表示无限制)',
  `allow_comment` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否允许评论',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态(0-禁用 1-启用)',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` bit(1) NOT NULL DEFAULT b'0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户博客空间表';

-- ================================================
-- 初始化数据
-- =============================================

-- 插入默认分类
INSERT INTO `blog_category` (`name`, `description`, `sort`) VALUES
('技术分享', '技术相关文章', 1),
('生活随笔', '生活感悟文章', 2),
('读书笔记', '读书心得分享', 3),
('前端开发', '前端技术文章', 4),
('后端开发', '后端技术文章', 5);

-- 插入默认标签
INSERT INTO `blog_tag` (`name`) VALUES
('Vue'), ('React'), ('Java'), ('Python'), ('Spring Boot'),
('Node.js'), ('数据库'), ('Docker'), ('微服务'), ('人工智能');
