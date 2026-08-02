package cn.iocoder.boot.nacosaidemo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 博客点赞实体
 */
@Data
@TableName("blog_like")
public class BlogLike {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long articleId;
    private Long commentId;
    private Long userId;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableLogic
    private Boolean deleted;
}
