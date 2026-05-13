package com.zcm.usermanagementsystem.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.zcm.usermanagementsystem.domain.UserTail;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class UserTailMapperTest {

    @Autowired
    UserTailMapper userTailMapper;

    @Test
    public void testQueryWrapper(){
        //构造查询条件
        QueryWrapper<UserTail> queryWrapper = new QueryWrapper<UserTail>()
                .select("name","phone","password","address")
                .like("address","北京").like("phone","9");
        //查询
        List<UserTail> userTails = userTailMapper.selectList(queryWrapper);
    }

    @Test
    public void testLambdaQueryWrapper(){
        //使用Lambda反射构造查询条件
        LambdaQueryWrapper<UserTail> queryWrapper = new LambdaQueryWrapper<UserTail>()
                .select(UserTail::getName,UserTail::getPhone,UserTail::getPassword,UserTail::getAddress)
                .like(UserTail::getAddress,"北京").like(UserTail::getPhone,"9");
        //查询
        List<UserTail> userTails = userTailMapper.selectList(queryWrapper);
    }

    @Test
    public void testUpdateByQueryWrapper(){
        //要更新的数据
        UserTail userTail = new UserTail();
        userTail.setPassword("123456");
        //更新条件
        QueryWrapper<UserTail> queryWrapper = new QueryWrapper<UserTail>().eq("name","李明");
        //更新
        userTailMapper.update(userTail,queryWrapper);
    }

    @Test
    public void testUpdateWrapper(){
        //要更新的数据
        List<String> lists = new ArrayList<>();
        lists.add("张伟");
        lists.add("陈静");
        lists.add("刘洋");
        UpdateWrapper<UserTail> updateWrapper = new UpdateWrapper<UserTail>()
                .setSql("password = '321'")
                .in("name",lists);
        //更新
        userTailMapper.update(null,updateWrapper);
    }

    @Test
    public void testCustomSqlUpdate(){
        //要更新的数据
        List<String> lists = new ArrayList<>();
        lists.add("张伟");
        lists.add("陈静");
        lists.add("刘洋");
        String password = "123321";
        QueryWrapper<UserTail> updateWrapper = new QueryWrapper<UserTail>().in("name",lists);
        //更新
        //调用自定义SQL方法
        userTailMapper.updatePasswordByNames(updateWrapper,password);
    }
}