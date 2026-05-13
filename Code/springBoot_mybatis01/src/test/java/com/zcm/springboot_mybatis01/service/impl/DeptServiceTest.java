package com.zcm.springboot_mybatis01.service.impl;

import com.zcm.springboot_mybatis01.domain.Dept;
import com.zcm.springboot_mybatis01.service.IDeptService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class DeptServiceTest {

    @Autowired
    IDeptService iDeptService;

    @Test
    public void findAllDept() {
        iDeptService.findAllDept().forEach(System.out::println);
    }

    @Test
    public void findByDeptId() {
        Dept dept = iDeptService.findByDeptId(1);
        System.out.println(dept);
    }

    @Test
    public void deleteUser() {
        iDeptService.deleteDept("腌臜");
    }

    @Test
    public void addUser() {
        iDeptService.addDept(new Dept(null,"Test","君士坦丁堡"));
    }

    @Test
    public void updateUser() {
        iDeptService.updateDept(new Dept(5,"腌臜","浙江杭州"));
    }
}