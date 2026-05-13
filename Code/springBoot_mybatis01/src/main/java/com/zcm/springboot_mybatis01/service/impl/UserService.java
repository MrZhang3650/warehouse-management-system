package com.zcm.springboot_mybatis01.service.impl;

import com.zcm.springboot_mybatis01.domain.User;
import com.zcm.springboot_mybatis01.mapper.UserMapper;
import com.zcm.springboot_mybatis01.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    @Autowired
    UserMapper userMapper;

    /**
     * 查询所有用户
     * @return
     */
    public List<User> findUserAll(){
        return userMapper.findUserAll();
    }

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    public User findByUserId(int id){
        return userMapper.findByUserId(id);
    }

    /**
     * 根据name删除用户
     * @param name
     * @return
     */
    public int deleteUser(String name){
        return userMapper.deleteUser(name);
    }

    /**
     * 添加用户
     * @param user
     * @return
     */
    public int addUser(User user){
        return userMapper.addUser(user);
    }

    public int updateUser(User user){
        return userMapper.updateUser(user);
    }
}
