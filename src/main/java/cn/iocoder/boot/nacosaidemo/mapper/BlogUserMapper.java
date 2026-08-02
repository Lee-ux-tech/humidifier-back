package cn.iocoder.boot.nacosaidemo.mapper;

import cn.iocoder.boot.nacosaidemo.entity.BlogUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 博客用户 Mapper
 */
@Mapper
public interface BlogUserMapper extends BaseMapper<BlogUser> {
}
