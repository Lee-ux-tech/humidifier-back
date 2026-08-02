package cn.iocoder.boot.nacosaidemo.controller;

import cn.iocoder.boot.nacosaidemo.entity.BlogArticle;
import cn.iocoder.boot.nacosaidemo.entity.BlogShare;
import cn.iocoder.boot.nacosaidemo.service.BlogArticleService;
import cn.iocoder.boot.nacosaidemo.service.BlogShareService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 博客文章控制器
 */
@RestController
@RequestMapping("/blog/article")
@CrossOrigin
public class BlogArticleController {

    @Autowired
    private BlogArticleService articleService;

    @Autowired
    private BlogShareService shareService;

    /**
     * 分页查询文章
     */
    @GetMapping("/page")
    public Map<String, Object> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Integer isPublished) {
        IPage<BlogArticle> page = articleService.page(pageNum, pageSize, title, categoryId, isPublished);
        return result(page);
    }

    /**
     * 公开文章分页查询
     */
    @GetMapping("/public-page")
    public Map<String, Object> publicPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {
        IPage<BlogArticle> page = articleService.publicPage(pageNum, pageSize, keyword);
        return result(page);
    }

    /**
     * 获取用户文章列表
     */
    @GetMapping("/user/{userId}")
    public Map<String, Object> userPage(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer isPublished) {
        IPage<BlogArticle> page = articleService.userPage(userId, pageNum, pageSize, isPublished);
        return result(page);
    }

    /**
     * 获取文章详情
     */
    @GetMapping("/get")
    public Map<String, Object> get(Long id) {
        BlogArticle article = articleService.getById(id);
        if (article != null) {
            // 增加浏览数
            articleService.incrementViewCount(id);
        }
        return result(article);
    }

    /**
     * 创建文章
     */
    @PostMapping("/create")
    public Map<String, Object> create(@RequestBody BlogArticle article) {
        // 模拟用户信息，实际应从登录态获取
        if (article.getUserId() == null) {
            article.setUserId(1L);
        }
        if (article.getUserNickname() == null) {
            article.setUserNickname("匿名用户");
        }
        BlogArticle created = articleService.create(article);
        return result(created);
    }

    /**
     * 更新文章
     */
    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody BlogArticle article) {
        articleService.update(article);
        return result(null);
    }

    /**
     * 删除文章
     */
    @DeleteMapping("/delete")
    public Map<String, Object> delete(Long id) {
        articleService.delete(id);
        return result(null);
    }

    /**
     * 发布文章
     */
    @PutMapping("/publish")
    public Map<String, Object> publish(Long id) {
        articleService.publish(id);
        return result(null);
    }

    /**
     * 取消发布
     */
    @PutMapping("/unpublish")
    public Map<String, Object> unpublish(Long id) {
        articleService.unpublish(id);
        return result(null);
    }

    /**
     * 点赞文章
     */
    @PostMapping("/like")
    public Map<String, Object> like(Long id, @RequestParam(required = false, defaultValue = "1") Long userId) {
        boolean success = articleService.like(id, userId);
        Map<String, Object> result = new HashMap<>();
        result.put("code", success ? 0 : 1);
        result.put("msg", success ? "点赞成功" : "已点赞");
        return result;
    }

    /**
     * 取消点赞
     */
    @PostMapping("/unlike")
    public Map<String, Object> unlike(Long id, @RequestParam(required = false, defaultValue = "1") Long userId) {
        boolean success = articleService.unlike(id, userId);
        Map<String, Object> result = new HashMap<>();
        result.put("code", success ? 0 : 1);
        result.put("msg", success ? "取消点赞成功" : "未点赞");
        return result;
    }

    /**
     * 分享文章
     */
    @PostMapping("/share")
    public Map<String, Object> share(
            Long id,
            @RequestParam(required = false, defaultValue = "1") Long userId,
            @RequestParam(required = false) String platform,
            @RequestParam(required = false) String shareUrl) {
        articleService.share(id, userId, platform, shareUrl);
        shareService.share(id, userId, platform, shareUrl);
        return result(null);
    }

    /**
     * 检查是否点赞
     */
    @GetMapping("/has-liked")
    public Map<String, Object> hasLiked(Long id, @RequestParam(required = false, defaultValue = "1") Long userId) {
        boolean hasLiked = articleService.hasLiked(id, userId);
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
