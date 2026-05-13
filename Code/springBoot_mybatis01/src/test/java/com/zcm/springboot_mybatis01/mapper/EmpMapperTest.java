package com.zcm.springboot_mybatis01.mapper;

import com.zcm.springboot_mybatis01.domain.Emp;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class EmpMapperTest {

    @Autowired
    EmpMapper empMapper;

    @Test
    public void findAllEmp() {
        Emp emp = empMapper.findAllEmp().get(0);
    }

    @Test
    public void findByEmpId() {
        Emp emp = empMapper.findByEmpId(1);
    }

    @Test
    public void deleteEmp() {
        empMapper.deleteEmp("Test");
    }

    @Test
    public void addEmp() {
        empMapper.addEmp(new Emp(null,"Test",0,"布宜诺斯艾利斯","12.00",2));
    }

    @Test
    public void updateUser() {
        empMapper.updateEmp(new Emp(8,"王麻子",79,"伊斯坦布尔","65800.00",3));
    }

    @Test
    public void findEmpAndDept() {
        Emp emp = empMapper.findEmpAndDept().get(0);
    }
}