package com.zcm.springboot_mybatis01.service.impl;

import com.zcm.springboot_mybatis01.domain.Emp;
import com.zcm.springboot_mybatis01.service.IEmpService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@SpringBootTest
@RunWith(SpringJUnit4ClassRunner.class)
public class EmpServiceTest {
    @Autowired
    IEmpService iEmpService;

    @Test
    public void findAllEmp() {
        iEmpService.findAllEmp().forEach(System.out::println);
    }

    @Test
    public void findByEmpId() {
        Emp emp = iEmpService.findByEmpId(1);
        System.out.println(emp);
    }

    @Test
    public void deleteEmp() {
        iEmpService.deleteEmp("桑斯");
    }

    @Test
    public void addEmp() {
        iEmpService.addEmp(new Emp(null,"桑斯",29,"重庆涪陵","9800.00",3));
    }

    @Test
    public void updateEmp() {
        iEmpService.updateEmp(new Emp(6,"洛桑",31,"河北张家口","12000.00",1));
    }

    @Test
    public void findEmpAndDept() {
        iEmpService.findEmpAndDept().forEach(System.out::println);
    }
}