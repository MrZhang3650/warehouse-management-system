package com.zcm.springboot_mybatis01.service;

import com.zcm.springboot_mybatis01.domain.User;

import java.util.List;

public interface IUserService {
    //查询所有用户
    List<User> findUserAll();
    //根据id查询
    User findByUserId(int id);
    //根据name删除用户
    int deleteUser(String name);
    //添加用户
    int addUser(User user);
    //修改用户
    int updateUser(User user);
}
