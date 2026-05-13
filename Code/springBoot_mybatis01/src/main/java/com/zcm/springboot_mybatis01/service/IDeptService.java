package com.zcm.springboot_mybatis01.service;

import com.zcm.springboot_mybatis01.domain.Dept;

import java.util.List;

public interface IDeptService {
    //查询所有用户
    List<Dept> findAllDept();
    //根据id查询
    Dept findByDeptId(int id);
    //根据name删除用户
    void deleteDept(String name);
    //添加用户
    void addDept(Dept Dept);
    //修改用户
    void updateDept(Dept Dept);
}
