package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogLike;
import cn.iocoder.boot.nacosaidemo.mapper.BlogLikeMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 博客点赞服务
 */
@Service
public class BlogLikeService {

    @Autowired
    private BlogLikeMapper likeMapper;

    /**
     * 检查用户是否点赞文章
     */
    public boolean hasLikedArticle(Long articleId, Long userId) {
        LambdaQueryWrapper<BlogLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogLike::getArticleId, articleId);
        wrapper.eq(BlogLike::getUserId, userId);
        wrapper.isNull(BlogLike::getCommentId);
        wrapper.eq(BlogLike::getDeleted, false);
        return likeMapper.selectCount(wrapper) > 0;
    }

    /**
     * 点赞文章
     */
    public void likeArticle(Long articleId, Long userId) {
        BlogLike like = new BlogLike();
        like.setArticleId(articleId);
        like.setUserId(userId);
        likeMapper.insert(like);
    }

    /**
     * 取消点赞文章
     */
    public boolean unlikeArticle(Long articleId, Long userId) {
        LambdaQueryWrapper<BlogLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogLike::getArticleId, articleId);
        wrapper.eq(BlogLike::getUserId, userId);
        wrapper.isNull(BlogLike::getCommentId);
        wrapper.eq(BlogLike::getDeleted, false);
        
        BlogLike like = likeMapper.selectOne(wrapper);
        if (like != null) {
            likeMapper.deleteById(like.getId());
            return true;
        }
        return false;
    }

    /**
     * 检查用户是否点赞评论
     */
    public boolean hasLikedComment(Long commentId, Long userId) {
        LambdaQueryWrapper<BlogLike> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogLike::getCommentId, commentId);
        wrapper.eq(BlogLike::getUserId, userId);
        wrapper.eq(BlogLike::getDeleted, false);
        return likeMapper.selectCount(wrapper) > 0;
    }

    /**
     * 点赞评论
     */
    public void likeComment(Long commentId, Long userId) {
        BlogLike like = new BlogLike();
        like.setCommentId(commentId);
        like.setUserId(userId);
        likeMapper.insert(like);
    }
}
