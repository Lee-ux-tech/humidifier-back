package cn.iocoder.boot.nacosaidemo.controller;

import cn.iocoder.boot.nacosaidemo.entity.BlogUser;
import cn.iocoder.boot.nacosaidemo.service.BlogUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 博客用户控制器
 */
@RestController
@RequestMapping("/blog/user")
@CrossOrigin
public class BlogUserController {

    @Autowired
    private BlogUserService userService;

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        String nickname = params.get("nickname");
        String email = params.get("email");
        String mobile = params.get("mobile");

        return userService.register(username, password, nickname, email, mobile);
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");

        return userService.login(username, password);
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/get")
    public Map<String, Object> get(Long id) {
        Map<String, Object> result = new HashMap<>();
        BlogUser user = userService.getById(id);
        if (user != null) {
            user.setPassword(null);
        }
        result.put("code", 0);
        result.put("data", user);
        return result;
    }

    /**
     * 更新用户信息
     */
    @PutMapping("/update")
    public Map<String, Object> update(@RequestBody BlogUser user) {
        Map<String, Object> result = new HashMap<>();
        userService.updateUser(user);
        result.put("code", 0);
        result.put("msg", "更新成功");
        return result;
    }

    /**
     * 修改密码
     */
    @PutMapping("/change-password")
    public Map<String, Object> changePassword(@RequestBody Map<String, String> params) {
        Long userId = Long.parseLong(params.get("userId"));
        String oldPassword = params.get("oldPassword");
        String newPassword = params.get("newPassword");

        return userService.changePassword(userId, oldPassword, newPassword);
    }

    /**
     * 修改头像
     */
    @PutMapping("/update-avatar")
    public Map<String, Object> updateAvatar(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        Long userId = Long.parseLong(params.get("userId").toString());
        String avatar = params.get("avatar").toString();

        userService.updateAvatar(userId, avatar);
        result.put("code", 0);
        result.put("msg", "头像更新成功");
        return result;
    }

    /**
     * 修改昵称
     */
    @PutMapping("/update-nickname")
    public Map<String, Object> updateNickname(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        Long userId = Long.parseLong(params.get("userId").toString());
        String nickname = params.get("nickname").toString();

        userService.updateNickname(userId, nickname);
        result.put("code", 0);
        result.put("msg", "昵称更新成功");
        return result;
    }
}
