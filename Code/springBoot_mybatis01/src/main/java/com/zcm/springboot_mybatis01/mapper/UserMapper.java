package com.zcm.springboot_mybatis01.mapper;

import com.zcm.springboot_mybatis01.domain.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper//标记这是mapper层
public interface UserMapper {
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
