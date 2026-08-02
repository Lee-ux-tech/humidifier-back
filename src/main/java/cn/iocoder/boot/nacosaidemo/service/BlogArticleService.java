package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogArticle;
import cn.iocoder.boot.nacosaidemo.mapper.BlogArticleMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.List;

/**
 * 博客文章服务
 */
@Service
public class BlogArticleService {

    @Autowired
    private BlogArticleMapper articleMapper;

    @Autowired
    private BlogLikeService likeService;

    @Autowired
    @Lazy
    private BlogCommentService commentService;

    /**
     * 分页查询文章
     */
    public IPage<BlogArticle> page(Integer pageNum, Integer pageSize, String title, Long categoryId, Integer isPublished) {
        Page<BlogArticle> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<BlogArticle> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(title)) {
            wrapper.like(BlogArticle::getTitle, title);
        }
        if (categoryId != null) {
            wrapper.eq(BlogArticle::getCategoryId, categoryId);
        }
        if (isPublished != null) {
            wrapper.eq(BlogArticle::getIsPublished, isPublished);
        }
        wrapper.eq(BlogArticle::getDeleted, false);
        wrapper.orderByDesc(BlogArticle::getCreateTime);
        return articleMapper.selectPage(page, wrapper);
    }

    /**
     * 公开文章分页查询
     */
    public IPage<BlogArticle> publicPage(Integer pageNum, Integer pageSize, String keyword) {
        Page<BlogArticle> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<BlogArticle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogArticle::getIsPublished, 1);
        wrapper.eq(BlogArticle::getIsPublic, 1);
        wrapper.eq(BlogArticle::getDeleted, false);
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(BlogArticle::getTitle, keyword)
                    .or().like(BlogArticle::getSummary, keyword));
        }
        wrapper.orderByDesc(BlogArticle::getCreateTime);
        return articleMapper.selectPage(page, wrapper);
    }

    /**
     * 查询用户文章列表
     */
    public IPage<BlogArticle> userPage(Long userId, Integer pageNum, Integer pageSize, Integer isPublished) {
        Page<BlogArticle> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<BlogArticle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogArticle::getUserId, userId);
        wrapper.eq(BlogArticle::getDeleted, false);
        if (isPublished != null) {
            wrapper.eq(BlogArticle::getIsPublished, isPublished);
        }
        wrapper.orderByDesc(BlogArticle::getCreateTime);
        return articleMapper.selectPage(page, wrapper);
    }

    /**
     * 获取文章详情
     */
    public BlogArticle getById(Long id) {
        return articleMapper.selectById(id);
    }

    /**
     * 创建文章
     */
    @Transactional
    public BlogArticle create(BlogArticle article) {
        article.setViewCount(0);
        article.setLikeCount(0);
        article.setCommentCount(0);
        article.setShareCount(0);
        if (article.getIsPublished() == null) {
            article.setIsPublished(0);
        }
        if (article.getIsPublic() == null) {
            article.setIsPublic(1);
        }
        articleMapper.insert(article);
        return article;
    }

    /**
     * 更新文章
     */
    @Transactional
    public void update(BlogArticle article) {
        articleMapper.updateById(article);
    }

    /**
     * 删除文章
     */
    @Transactional
    public void delete(Long id) {
        articleMapper.deleteById(id);
    }

    /**
     * 发布文章
     */
    @Transactional
    public void publish(Long id) {
        BlogArticle article = new BlogArticle();
        article.setId(id);
        article.setIsPublished(1);
        articleMapper.updateById(article);
    }

    /**
     * 取消发布
     */
    @Transactional
    public void unpublish(Long id) {
        BlogArticle article = new BlogArticle();
        article.setId(id);
        article.setIsPublished(0);
        articleMapper.updateById(article);
    }

    /**
     * 增加浏览数
     */
    @Transactional
    public void incrementViewCount(Long id) {
        BlogArticle article = articleMapper.selectById(id);
        if (article != null) {
            article.setViewCount(article.getViewCount() + 1);
            articleMapper.updateById(article);
        }
    }

    /**
     * 点赞文章
     */
    @Transactional
    public boolean like(Long articleId, Long userId) {
        // 检查是否已点赞
        if (likeService.hasLikedArticle(articleId, userId)) {
            return false;
        }
        // 添加点赞记录
        likeService.likeArticle(articleId, userId);
        // 更新点赞数
        BlogArticle article = articleMapper.selectById(articleId);
        if (article != null) {
            article.setLikeCount(article.getLikeCount() + 1);
            articleMapper.updateById(article);
        }
        return true;
    }

    /**
     * 取消点赞文章
     */
    @Transactional
    public boolean unlike(Long articleId, Long userId) {
        // 删除点赞记录
        if (likeService.unlikeArticle(articleId, userId)) {
            // 更新点赞数
            BlogArticle article = articleMapper.selectById(articleId);
            if (article != null && article.getLikeCount() > 0) {
                article.setLikeCount(article.getLikeCount() - 1);
                articleMapper.updateById(article);
            }
            return true;
        }
        return false;
    }

    /**
     * 分享文章
     */
    @Transactional
    public void share(Long articleId, Long userId, String platform, String shareUrl) {
        BlogArticle article = articleMapper.selectById(articleId);
        if (article != null) {
            article.setShareCount(article.getShareCount() + 1);
            articleMapper.updateById(article);
        }
    }

    /**
     * 检查用户是否点赞
     */
    public boolean hasLiked(Long articleId, Long userId) {
        return likeService.hasLikedArticle(articleId, userId);
    }

    /**
     * 获取用户最近的文章
     */
    public List<BlogArticle> getRecentByUserId(Long userId, Integer limit) {
        LambdaQueryWrapper<BlogArticle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogArticle::getUserId, userId);
        wrapper.eq(BlogArticle::getIsPublished, 1);
        wrapper.eq(BlogArticle::getDeleted, false);
        wrapper.orderByDesc(BlogArticle::getCreateTime);
        wrapper.last("LIMIT " + limit);
        return articleMapper.selectList(wrapper);
    }

    /**
     * 增加评论数
     */
    @Transactional
    public void incrementCommentCount(Long id) {
        BlogArticle article = articleMapper.selectById(id);
        if (article != null) {
            article.setCommentCount(article.getCommentCount() + 1);
            articleMapper.updateById(article);
        }
    }

    /**
     * 减少评论数
     */
    @Transactional
    public void decrementCommentCount(Long id) {
        BlogArticle article = articleMapper.selectById(id);
        if (article != null && article.getCommentCount() > 0) {
            article.setCommentCount(article.getCommentCount() - 1);
            articleMapper.updateById(article);
        }
    }

    /**
     * 获取用户文章数量
     */
    public long countByUserId(Long userId) {
        LambdaQueryWrapper<BlogArticle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogArticle::getUserId, userId);
        wrapper.eq(BlogArticle::getDeleted, false);
        return articleMapper.selectCount(wrapper);
    }
}
