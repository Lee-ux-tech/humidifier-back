package cn.iocoder.boot.nacosaidemo.mapper;

import cn.iocoder.boot.nacosaidemo.entity.BlogTag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 博客标签 Mapper
 */
@Mapper
public interface BlogTagMapper extends BaseMapper<BlogTag> {
}
