package cn.iocoder.boot.nacosaidemo.mapper;

import cn.iocoder.boot.nacosaidemo.entity.BlogComment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 博客评论 Mapper
 */
@Mapper
public interface BlogCommentMapper extends BaseMapper<BlogComment> {
}
