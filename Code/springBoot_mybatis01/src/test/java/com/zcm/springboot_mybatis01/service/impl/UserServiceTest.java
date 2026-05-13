package com.zcm.springboot_mybatis01.service.impl;

import com.zcm.springboot_mybatis01.domain.User;
import com.zcm.springboot_mybatis01.service.IUserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class UserServiceTest {

    @Autowired
    private IUserService iUserService;

    @Test
    public void findUserAll() {
        iUserService.findUserAll().forEach(System.out::println);
    }

    @Test
    public void findByUserId() {
        User user = iUserService.findByUserId(1);
        System.out.println(user);
    }

    @Test
    public void deleteUser() {
        iUserService.deleteUser("哦哦哦");
    }

    @Test
    public void addUser() {
        iUserService.addUser(new User(null,"your","654321","哦哦哦"));
    }

    @Test
    public void updateUser() {
        iUserService.updateUser(new User(16,"Test","159753","略略略"));
    }
}