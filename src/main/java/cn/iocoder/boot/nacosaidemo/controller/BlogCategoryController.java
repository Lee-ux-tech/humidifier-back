package cn.iocoder.boot.nacosaidemo.controller;

import cn.iocoder.boot.nacosaidemo.entity.BlogCategory;
import cn.iocoder.boot.nacosaidemo.service.BlogCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 博客分类控制器
 */
@RestController
@RequestMapping("/blog/category")
@CrossOrigin
public class BlogCategoryController {

    @Autowired
    private BlogCategoryService categoryService;

    /**
     * 获取所有分类
     */
    @GetMapping("/list")
    public Map<String, Object> list() {
        List<BlogCategory> list = categoryService.getAllEnabled();
        return result(list);
    }

    /**
     * 获取分类详情
     */
    @GetMapping("/get")
    public Map<String, Object> get(Long id) {
        BlogCategory category = categoryService.getById(id);
        return result(category);
    }

    /**
     * 创建分类
     */
    @PostMapping("/create")
    public Map<String, Object> create(@RequestBody BlogCategory category) {
        BlogCategory created = categoryService.create(category);
        return result(created);
    }

    /**
     * 更新分类
     */
    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody BlogCategory category) {
        categoryService.update(category);
        return result(null);
    }

    /**
     * 删除分类
     */
    @DeleteMapping("/delete")
    public Map<String, Object> delete(Long id) {
        categoryService.delete(id);
        return result(null);
    }

    private Map<String, Object> result(Object data) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0);
        result.put("data", data);
        return result;
    }
}
