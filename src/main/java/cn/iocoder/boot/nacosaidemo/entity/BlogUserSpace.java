package cn.iocoder.boot.nacosaidemo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户博客空间实体
 */
@Data
@TableName("blog_user_space")
public class BlogUserSpace {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String spaceName;
    private String spaceIntro;
    private String spaceAvatar;
    private Integer minLevel;
    private Integer maxArticles;
    private Integer allowComment;
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Boolean deleted;
}
