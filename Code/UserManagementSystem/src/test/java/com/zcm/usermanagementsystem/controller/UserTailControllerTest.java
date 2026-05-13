package com.zcm.usermanagementsystem.controller;

import com.zcm.usermanagementsystem.domain.UserTail;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserTailControllerTest {
    @Autowired
    private UserTailController userTailController;

    @Test
    public void listUserTail(){
        userTailController.list();
    }

    @Test
    public void insertUserTail(){
        UserTail userTail = new UserTail();
        userTail.setId(99);
        userTail.setName("zcm");
        userTail.setPhone("123456789");
        userTail.setPassword("123456");
        userTail.setAddress("北京");
        userTail.setStoreId(2);
        userTail.setStatus("T");
        userTailController.saves(userTail);
    }

}