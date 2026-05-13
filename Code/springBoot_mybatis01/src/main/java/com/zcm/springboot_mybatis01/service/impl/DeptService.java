package com.zcm.springboot_mybatis01.service.impl;

import com.zcm.springboot_mybatis01.domain.Dept;
import com.zcm.springboot_mybatis01.mapper.DeptMapper;
import com.zcm.springboot_mybatis01.service.IDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeptService implements IDeptService {
    @Autowired
    DeptMapper deptMapper;

    /**
     * 查询所有用户
     * @return
     */
    public List<Dept> findAllDept(){
        return deptMapper.findAllDept();
    }

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    public Dept findByDeptId(int id){
        return deptMapper.findByDeptId(id);
    }

    /**
     * 根据name删除用户
     *
     * @param name
     */
    public void deleteDept(String name){
        deptMapper.deleteDept(name);
    }

    /**
     * 添加用户
     *
     * @param dept
     */
    public void addDept(Dept dept){
        deptMapper.addDept(dept);
    }

    public void updateDept(Dept dept){
        deptMapper.updateDept(dept);
    }
}
