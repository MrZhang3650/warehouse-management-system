package com.zcm.springboot_mybatis01.service;

import com.zcm.springboot_mybatis01.domain.Emp;

import java.util.List;

public interface IEmpService {
    //查询所有用户
    List<Emp> findAllEmp();
    //根据id查询
    Emp findByEmpId(int id);
    //根据name删除用户
    int deleteEmp(String name);
    //添加用户
    int addEmp(Emp emp);
    //修改用户
    int updateEmp(Emp emp);
    //联表查询
    List<Emp> findEmpAndDept();
}
