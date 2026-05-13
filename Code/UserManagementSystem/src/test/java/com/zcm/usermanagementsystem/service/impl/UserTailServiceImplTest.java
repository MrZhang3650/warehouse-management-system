package com.zcm.usermanagementsystem.service.impl;

import com.zcm.usermanagementsystem.domain.UserTail;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserTailServiceImplTest {

    @Autowired
    UserTailServiceImpl userTailServiceImpl;

    /**
     * 测试查询
     */
    @Test
    public void testSelect(){
        userTailServiceImpl.list();
    }

}