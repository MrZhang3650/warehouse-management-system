package com.zcm.springboot_mybatis01.mapper;

import com.zcm.springboot_mybatis01.domain.User;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void findUserAll() {
        User user = userMapper.findUserAll().get(0);
    }

    @Test
    public void findByUserId() {
        User userById = userMapper.findByUserId(1);
    }

    @Test
    public void deleteUser() {
        userMapper.deleteUser("啊啊啊");
    }

    @Test
    public void addUser() {
        userMapper.addUser(new User(null,"apxe","123456", "啊啊啊"));
    }

    @Test
    public void updateUser() {
        userMapper.updateUser(new User(18,"ccc","654321", "锵锵锵"));
    }
}