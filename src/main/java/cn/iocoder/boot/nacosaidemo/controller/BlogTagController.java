package cn.iocoder.boot.nacosaidemo.controller;

import cn.iocoder.boot.nacosaidemo.entity.BlogTag;
import cn.iocoder.boot.nacosaidemo.service.BlogTagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 博客标签控制器
 */
@RestController
@RequestMapping("/blog/tag")
@CrossOrigin
public class BlogTagController {

    @Autowired
    private BlogTagService tagService;

    /**
     * 获取所有标签
     */
    @GetMapping("/list")
    public Map<String, Object> list() {
        List<BlogTag> list = tagService.getAll();
        return result(list);
    }

    /**
     * 获取标签详情
     */
    @GetMapping("/get")
    public Map<String, Object> get(Long id) {
        BlogTag tag = tagService.getById(id);
        return result(tag);
    }

    /**
     * 创建标签
     */
    @PostMapping("/create")
    public Map<String, Object> create(@RequestBody BlogTag tag) {
        BlogTag created = tagService.create(tag);
        return result(created);
    }

    /**
     * 更新标签
     */
    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody BlogTag tag) {
        tagService.update(tag);
        return result(tag);
    }

    /**
     * 删除标签
     */
    @DeleteMapping("/delete")
    public Map<String, Object> delete(Long id) {
        tagService.delete(id);
        return result(null);
    }

    private Map<String, Object> result(Object data) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0);
        result.put("data", data);
        return result;
    }
}
