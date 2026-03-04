package com.learn.ml.service;

import com.learn.ml.model.User;
import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {
    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户对象
     */
    User getUserById(Long id);

    /**
     * 查询所有用户
     * @return 用户列表
     */
    List<User> getAllUsers();

    /**
     * 新增用户
     * @param user 用户对象
     * @return 用户对象（包含ID）
     */
    User createUser(User user);

    /**
     * 更新用户
     * @param user 用户对象
     * @return 用户对象
     */
    User updateUser(User user);

    /**
     * 删除用户
     * @param id 用户ID
     * @return 是否删除成功
     */
    boolean deleteUser(Long id);
}