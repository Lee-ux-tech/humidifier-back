package cn.iocoder.boot.nacosaidemo.mapper;

import cn.iocoder.boot.nacosaidemo.entity.BlogLike;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 博客点赞 Mapper
 */
@Mapper
public interface BlogLikeMapper extends BaseMapper<BlogLike> {
}
