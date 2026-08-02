package cn.iocoder.boot.nacosaidemo.controller;

import cn.iocoder.boot.nacosaidemo.entity.BlogUserSpace;
import cn.iocoder.boot.nacosaidemo.service.BlogUserSpaceService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户博客空间控制器
 */
@RestController
@RequestMapping("/blog/user-space")
@CrossOrigin
public class BlogUserSpaceController {

    @Autowired
    private BlogUserSpaceService userSpaceService;

    /**
     * 分页查询用户空间
     */
    @GetMapping("/page")
    public Map<String, Object> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<BlogUserSpace> page = userSpaceService.page(pageNum, pageSize);
        return result(page);
    }

    /**
     * 获取用户空间详情
     */
    @GetMapping("/get")
    public Map<String, Object> get(Long id) {
        BlogUserSpace space = userSpaceService.getById(id);
        return result(space);
    }

    /**
     * 获取我的博客空间
     */
    @GetMapping("/my")
    public Map<String, Object> mySpace(@RequestParam(required = false, defaultValue = "1") Long userId) {
        BlogUserSpace space = userSpaceService.getByUserId(userId);
        return result(space);
    }

    /**
     * 创建用户博客空间
     */
    @PostMapping("/create")
    public Map<String, Object> create(@RequestBody BlogUserSpace space) {
        BlogUserSpace created = userSpaceService.create(space);
        return result(created);
    }

    /**
     * 更新用户博客空间
     */
    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody BlogUserSpace space) {
        userSpaceService.update(space);
        return result(null);
    }

    /**
     * 分配用户博客空间（管理员使用）
     */
    @PostMapping("/assign")
    public Map<String, Object> assign(@RequestParam Long userId, @RequestBody BlogUserSpace space) {
        BlogUserSpace assigned = userSpaceService.assign(userId, space);
        return result(assigned);
    }

    private Map<String, Object> result(Object data) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0);
        result.put("data", data);
        return result;
    }
}
