package com.mall.dao;

import com.mall.entity.User;
import com.mall.util.PasswordUtil;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户数据访问（演示版本内存存储）。口令以加盐 SHA-256 摘要保存，不存明文。
 */
public class UserDao {
    private static Map<String, User> users = new HashMap<String, User>();

    static {
        users.put("admin", new User("admin", PasswordUtil.hash("123456")));
        users.put("zhangsan", new User("zhangsan", PasswordUtil.hash("123456")));
    }

    public User findByUsername(String username) {
        return users.get(username);
    }

    /**
     * 校验登录口令；入参为原始口令，与已存摘要比对。
     */
    public boolean checkLogin(String username, String rawPassword) {
        User user = users.get(username);
        return user != null && PasswordUtil.matches(rawPassword, user.getPassword());
    }

    /**
     * 新增用户；调用方需先对口令做 {@link PasswordUtil#hash}，本方法不再重复摘要。
     */
    public boolean addUser(User user) {
        if (users.containsKey(user.getUsername())) {
            return false;
        }
        users.put(user.getUsername(), user);
        return true;
    }

    /**
     * 修改口令：先校验原口令摘要，通过后保存新口令摘要。
     */
    public boolean changePassword(String username, String oldRawPassword, String newRawPassword) {
        User user = users.get(username);
        if (user != null && PasswordUtil.matches(oldRawPassword, user.getPassword())) {
            user.setPassword(PasswordUtil.hash(newRawPassword));
            return true;
        }
        return false;
    }
}
