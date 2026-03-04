package com.learn.ml.service.impl;

import com.learn.ml.dao.UserDao;
import com.learn.ml.model.User;
import com.learn.ml.service.UserService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserDao userDao;

    @Override
    public User getUserById(Long id) {
        return userDao.selectById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.selectAll();
    }

    @Override
    public User createUser(User user) {
        userDao.insert(user);
        return user;
    }

    @Override
    public User updateUser(User user) {
        userDao.update(user);
        return user;
    }

    @Override
    public boolean deleteUser(Long id) {
        int result = userDao.delete(id);
        return result > 0;
    }
}