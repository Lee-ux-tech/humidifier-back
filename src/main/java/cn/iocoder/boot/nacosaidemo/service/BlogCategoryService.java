package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogCategory;
import cn.iocoder.boot.nacosaidemo.mapper.BlogCategoryMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 博客分类服务
 */
@Service
public class BlogCategoryService {

    @Autowired
    private BlogCategoryMapper categoryMapper;

    /**
     * 获取所有启用的分类
     */
    public List<BlogCategory> getAllEnabled() {
        LambdaQueryWrapper<BlogCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogCategory::getStatus, 1);
        wrapper.eq(BlogCategory::getDeleted, false);
        wrapper.orderByAsc(BlogCategory::getSort);
        return categoryMapper.selectList(wrapper);
    }

    /**
     * 根据ID获取分类
     */
    public BlogCategory getById(Long id) {
        return categoryMapper.selectById(id);
    }

    /**
     * 创建分类
     */
    public BlogCategory create(BlogCategory category) {
        if (category.getSort() == null) {
            category.setSort(0);
        }
        if (category.getStatus() == null) {
            category.setStatus(1);
        }
        categoryMapper.insert(category);
        return category;
    }

    /**
     * 更新分类
     */
    public void update(BlogCategory category) {
        categoryMapper.updateById(category);
    }

    /**
     * 删除分类
     */
    public void delete(Long id) {
        categoryMapper.deleteById(id);
    }
}
