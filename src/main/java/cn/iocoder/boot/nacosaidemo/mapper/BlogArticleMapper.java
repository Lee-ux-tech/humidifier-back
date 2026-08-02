package cn.iocoder.boot.nacosaidemo.mapper;

import cn.iocoder.boot.nacosaidemo.entity.BlogArticle;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 博客文章 Mapper
 */
@Mapper
public interface BlogArticleMapper extends BaseMapper<BlogArticle> {
}
