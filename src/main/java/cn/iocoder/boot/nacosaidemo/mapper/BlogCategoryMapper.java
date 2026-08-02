package cn.iocoder.boot.nacosaidemo.mapper;

import cn.iocoder.boot.nacosaidemo.entity.BlogCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 博客分类 Mapper
 */
@Mapper
public interface BlogCategoryMapper extends BaseMapper<BlogCategory> {
}
