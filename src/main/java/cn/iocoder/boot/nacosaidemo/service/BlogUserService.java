package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogUser;
import cn.iocoder.boot.nacosaidemo.mapper.BlogUserMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 博客用户服务
 */
@Service
public class BlogUserService {

    @Autowired
    private BlogUserMapper userMapper;

    /**
     * 用户注册
     */
    public Map<String, Object> register(String username, String password, String nickname,
                                         String email, String mobile) {
        Map<String, Object> result = new HashMap<>();

        // 检查用户名是否已存在
        if (getByUsername(username) != null) {
            result.put("code", 1);
            result.put("msg", "用户名已存在");
            return result;
        }

        // 创建用户
        BlogUser user = new BlogUser();
        user.setUsername(username);
        user.setPassword(encryptPassword(password));
        user.setNickname(nickname != null ? nickname : username);
        user.setEmail(email);
        user.setMobile(mobile);
        user.setLevel(0); // 默认普通用户
        user.setStatus(1); // 启用
        user.setSex(0);

        userMapper.insert(user);

        result.put("code", 0);
        result.put("msg", "注册成功");
        result.put("data", user);
        return result;
    }

    /**
     * 用户登录
     */
    public Map<String, Object> login(String username, String password) {
        Map<String, Object> result = new HashMap<>();

        BlogUser user = getByUsername(username);
        if (user == null) {
            result.put("code", 1);
            result.put("msg", "用户不存在");
            return result;
        }

        if (user.getStatus() == 0) {
            result.put("code", 1);
            result.put("msg", "用户已被禁用");
            return result;
        }

        // 验证密码
        if (!user.getPassword().equals(encryptPassword(password))) {
            result.put("code", 1);
            result.put("msg", "密码错误");
            return result;
        }

        // 生成Token（简化版，实际应该用JWT）
        String token = UUID.randomUUID().toString().replace("-", "");

        // 更新登录信息
        user.setLoginIp("127.0.0.1");
        user.setLoginDate(LocalDateTime.now());
        userMapper.updateById(user);

        result.put("code", 0);
        result.put("msg", "登录成功");
        result.put("token", token);

        // 返回用户信息（不包含密码）
        user.setPassword(null);
        result.put("user", user);

        return result;
    }

    /**
     * 根据用户名获取用户
     */
    public BlogUser getByUsername(String username) {
        LambdaQueryWrapper<BlogUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BlogUser::getUsername, username);
        wrapper.eq(BlogUser::getDeleted, false);
        return userMapper.selectOne(wrapper);
    }

    /**
     * 根据ID获取用户
     */
    public BlogUser getById(Long id) {
        return userMapper.selectById(id);
    }

    /**
     * 更新用户信息
     */
    public void updateUser(BlogUser user) {
        userMapper.updateById(user);
    }

    /**
     * 修改密码
     */
    public Map<String, Object> changePassword(Long userId, String oldPassword, String newPassword) {
        Map<String, Object> result = new HashMap<>();

        BlogUser user = userMapper.selectById(userId);
        if (user == null) {
            result.put("code", 1);
            result.put("msg", "用户不存在");
            return result;
        }

        if (!user.getPassword().equals(encryptPassword(oldPassword))) {
            result.put("code", 1);
            result.put("msg", "原密码错误");
            return result;
        }

        user.setPassword(encryptPassword(newPassword));
        userMapper.updateById(user);

        result.put("code", 0);
        result.put("msg", "密码修改成功");
        return result;
    }

    /**
     * 修改头像
     */
    public void updateAvatar(Long userId, String avatar) {
        BlogUser user = new BlogUser();
        user.setId(userId);
        user.setAvatar(avatar);
        userMapper.updateById(user);
    }

    /**
     * 修改昵称
     */
    public void updateNickname(Long userId, String nickname) {
        BlogUser user = new BlogUser();
        user.setId(userId);
        user.setNickname(nickname);
        userMapper.updateById(user);
    }

    /**
     * 密码加密（MD5简单加密，实际应该用BCrypt）
     */
    private String encryptPassword(String password) {
        return DigestUtils.md5DigestAsHex(("blog" + password + "salt").getBytes());
    }
}
