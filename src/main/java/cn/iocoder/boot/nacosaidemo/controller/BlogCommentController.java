package cn.iocoder.boot.nacosaidemo.controller;

import cn.iocoder.boot.nacosaidemo.entity.BlogComment;
import cn.iocoder.boot.nacosaidemo.service.BlogCommentService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 博客评论控制器
 */
@RestController
@RequestMapping("/blog/comment")
@CrossOrigin
public class BlogCommentController {

    @Autowired
    private BlogCommentService commentService;

    /**
     * 分页查询文章评论
     */
    @GetMapping("/page")
    public Map<String, Object> page(
            @RequestParam Long articleId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<BlogComment> page = commentService.pageByArticle(articleId, pageNum, pageSize);
        return result(page);
    }

    /**
     * 创建评论
     */
    @PostMapping("/create")
    public Map<String, Object> create(@RequestBody BlogComment comment) {
        // 模拟用户信息，实际应从登录态获取
        if (comment.getUserId() == null) {
            comment.setUserId(1L);
        }
        if (comment.getUserNickname() == null) {
            comment.setUserNickname("匿名用户");
        }
        BlogComment created = commentService.create(comment);
        return result(created);
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/delete")
    public Map<String, Object> delete(Long id) {
        commentService.delete(id);
        return result(null);
    }

    /**
     * 点赞评论
     */
    @PostMapping("/like")
    public Map<String, Object> like(Long id, @RequestParam(required = false, defaultValue = "1") Long userId) {
        boolean success = commentService.like(id, userId);
        Map<String, Object> result = new HashMap<>();
        result.put("code", success ? 0 : 1);
        result.put("msg", success ? "点赞成功" : "已点赞");
        return result;
    }

    /**
     * 检查是否点赞
     */
    @GetMapping("/has-liked")
    public Map<String, Object> hasLiked(Long id, @RequestParam(required = false, defaultValue = "1") Long userId) {
        boolean hasLiked = commentService.hasLiked(id, userId);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0);
        result.put("data", hasLiked);
        return result;
    }

    private Map<String, Object> result(Object data) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0);
        result.put("data", data);
        return result;
    }
}
