package com.zcm.springboot_mybatis01.mapper;

import com.zcm.springboot_mybatis01.domain.Dept;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class DeptMapperTest {

    @Autowired
    DeptMapper deptMapper;

    @Test
    public void findAllDept() {
        Dept dept = deptMapper.findAllDept().get(0);
    }

    @Test
    public void findByDeptId() {
        Dept dept = deptMapper.findByDeptId(1);
    }

    @Test
    public void deleteDept() {
        deptMapper.deleteDept("Test");
    }

    @Test
    public void addDept() {
        deptMapper.addDept(new Dept(null,"Test","君士坦丁堡"));
    }

    @Test
    public void updateDept() {
        deptMapper.updateDept(new Dept(7,"T——T","浙江杭州"));
    }
}