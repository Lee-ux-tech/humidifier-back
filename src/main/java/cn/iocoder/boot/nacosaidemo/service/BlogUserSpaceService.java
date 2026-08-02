package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogUserSpace;
import cn.iocoder.boot.nacosaidemo.mapper.BlogUserSpaceMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户博客空间服务
 */
@Service
public class BlogUserSpaceService {

    @Autowired
    private BlogUserSpaceMapper userSpaceMapper;

    /**
     * 分页查询用户空间
     */
    public IPage<BlogUserSpace> page(Integer pageNum, Integer pageSize) {
        Page<BlogUserSpace> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<BlogUserSpace> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogUserSpace::getDeleted, false);
        wrapper.orderByDesc(BlogUserSpace::getCreateTime);
        return userSpaceMapper.selectPage(page, wrapper);
    }

    /**
     * 根据用户ID获取空间
     */
    public BlogUserSpace getByUserId(Long userId) {
        LambdaQueryWrapper<BlogUserSpace> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogUserSpace::getUserId, userId);
        wrapper.eq(BlogUserSpace::getDeleted, false);
        return userSpaceMapper.selectOne(wrapper);
    }

    /**
     * 根据ID获取空间
     */
    public BlogUserSpace getById(Long id) {
        return userSpaceMapper.selectById(id);
    }

    /**
     * 创建用户空间
     */
    public BlogUserSpace create(BlogUserSpace space) {
        if (space.getMinLevel() == null) {
            space.setMinLevel(0);
        }
        if (space.getMaxArticles() == null) {
            space.setMaxArticles(10);
        }
        if (space.getAllowComment() == null) {
            space.setAllowComment(1);
        }
        if (space.getStatus() == null) {
            space.setStatus(1);
        }
        userSpaceMapper.insert(space);
        return space;
    }

    /**
     * 更新用户空间
     */
    public void update(BlogUserSpace space) {
        userSpaceMapper.updateById(space);
    }

    /**
     * 分配用户空间
     */
    public BlogUserSpace assign(Long userId, BlogUserSpace space) {
        BlogUserSpace existing = getByUserId(userId);
        if (existing != null) {
            space.setId(existing.getId());
            space.setUserId(userId);
            userSpaceMapper.updateById(space);
            return space;
        } else {
            space.setUserId(userId);
            return create(space);
        }
    }

    /**
     * 检查用户是否有博客空间
     */
    public boolean hasSpace(Long userId) {
        LambdaQueryWrapper<BlogUserSpace> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogUserSpace::getUserId, userId);
        wrapper.eq(BlogUserSpace::getStatus, 1);
        wrapper.eq(BlogUserSpace::getDeleted, false);
        return userSpaceMapper.selectCount(wrapper) > 0;
    }
}
