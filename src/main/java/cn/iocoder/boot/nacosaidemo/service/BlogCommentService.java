package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogComment;
import cn.iocoder.boot.nacosaidemo.mapper.BlogCommentMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 博客评论服务
 */
@Service
public class BlogCommentService {

    @Autowired
    private BlogCommentMapper commentMapper;

    @Autowired
    private BlogLikeService likeService;

    @Autowired
    private BlogArticleService articleService;

    /**
     * 分页查询文章评论
     */
    public IPage<BlogComment> pageByArticle(Long articleId, Integer pageNum, Integer pageSize) {
        Page<BlogComment> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<BlogComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogComment::getArticleId, articleId);
        wrapper.eq(BlogComment::getParentId, null); // 只查顶级评论
        wrapper.eq(BlogComment::getStatus, 1);
        wrapper.eq(BlogComment::getDeleted, false);
        wrapper.orderByDesc(BlogComment::getCreateTime);
        
        IPage<BlogComment> result = commentMapper.selectPage(page, wrapper);
        
        // 加载子评论
        for (BlogComment comment : result.getRecords()) {
            comment.setChildren(getChildren(comment.getId()));
        }
        
        return result;
    }

    /**
     * 获取子评论
     */
    private List<BlogComment> getChildren(Long parentId) {
        LambdaQueryWrapper<BlogComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogComment::getParentId, parentId);
        wrapper.eq(BlogComment::getStatus, 1);
        wrapper.eq(BlogComment::getDeleted, false);
        wrapper.orderByAsc(BlogComment::getCreateTime);
        return commentMapper.selectList(wrapper);
    }

    /**
     * 创建评论
     */
    @Transactional
    public BlogComment create(BlogComment comment) {
        if (comment.getParentId() == null) {
            comment.setParentId(0L);
        }
        if (comment.getLikeCount() == null) {
            comment.setLikeCount(0);
        }
        if (comment.getStatus() == null) {
            comment.setStatus(1);
        }
        commentMapper.insert(comment);
        
        // 更新文章评论数
        articleService.incrementCommentCount(comment.getArticleId());
        
        return comment;
    }

    /**
     * 删除评论
     */
    @Transactional
    public void delete(Long id) {
        BlogComment comment = commentMapper.selectById(id);
        if (comment != null) {
            commentMapper.deleteById(id);
            // 更新文章评论数
            articleService.decrementCommentCount(comment.getArticleId());
        }
    }

    /**
     * 点赞评论
     */
    @Transactional
    public boolean like(Long commentId, Long userId) {
        if (likeService.hasLikedComment(commentId, userId)) {
            return false;
        }
        likeService.likeComment(commentId, userId);
        
        BlogComment comment = commentMapper.selectById(commentId);
        if (comment != null) {
            comment.setLikeCount(comment.getLikeCount() + 1);
            commentMapper.updateById(comment);
        }
        return true;
    }

    /**
     * 检查用户是否点赞评论
     */
    public boolean hasLiked(Long commentId, Long userId) {
        return likeService.hasLikedComment(commentId, userId);
    }

    /**
     * 获取用户评论数
     */
    public long countByUserId(Long userId) {
        LambdaQueryWrapper<BlogComment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogComment::getUserId, userId);
        wrapper.eq(BlogComment::getDeleted, false);
        return commentMapper.selectCount(wrapper);
    }
}
