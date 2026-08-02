package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogTag;
import cn.iocoder.boot.nacosaidemo.mapper.BlogTagMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 博客标签服务
 */
@Service
public class BlogTagService {

    @Autowired
    private BlogTagMapper tagMapper;

    /**
     * 获取所有标签
     */
    public List<BlogTag> getAll() {
        LambdaQueryWrapper<BlogTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogTag::getDeleted, false);
        wrapper.orderByDesc(BlogTag::getArticleCount);
        return tagMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取标签
     */
    public BlogTag getById(Long id) {
        return tagMapper.selectById(id);
    }

    /**
     * 根据名称获取标签
     */
    public BlogTag getByName(String name) {
        LambdaQueryWrapper<BlogTag> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogTag::getName, name);
        wrapper.eq(BlogTag::getDeleted, false);
        return tagMapper.selectOne(wrapper);
    }

    /**
     * 创建标签
     */
    public BlogTag create(BlogTag tag) {
        if (tag.getArticleCount() == null) {
            tag.setArticleCount(0);
        }
        tagMapper.insert(tag);
        return tag;
    }

    /**
     * 更新标签
     */
    public void update(BlogTag tag) {
        tagMapper.updateById(tag);
    }

    /**
     * 删除标签
     */
    public void delete(Long id) {
        tagMapper.deleteById(id);
    }

    /**
     * 增加文章数量
     */
    public void incrementArticleCount(Long id) {
        BlogTag tag = tagMapper.selectById(id);
        if (tag != null) {
            tag.setArticleCount(tag.getArticleCount() + 1);
            tagMapper.updateById(tag);
        }
    }

    /**
     * 减少文章数量
     */
    public void decrementArticleCount(Long id) {
        BlogTag tag = tagMapper.selectById(id);
        if (tag != null && tag.getArticleCount() > 0) {
            tag.setArticleCount(tag.getArticleCount() - 1);
            tagMapper.updateById(tag);
        }
    }
}
