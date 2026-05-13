package com.zcm.springboot_mybatis01.service.impl;

import com.zcm.springboot_mybatis01.domain.Emp;
import com.zcm.springboot_mybatis01.mapper.EmpMapper;
import com.zcm.springboot_mybatis01.service.IEmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService implements IEmpService {
    @Autowired
    EmpMapper empMapper;

    /**
     * 查询所有用户
     * @return
     */
    public List<Emp> findAllEmp(){
        return empMapper.findAllEmp();
    }

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    public Emp findByEmpId(int id){
        return empMapper.findByEmpId(id);
    }

    /**
     * 根据name删除用户
     *
     * @param name
     */
    public int deleteEmp(String name){
        return empMapper.deleteEmp(name);
    }

    /**
     * 添加用户
     *
     * @param emp
     */
    public int addEmp(Emp emp){
        return empMapper.addEmp(emp);
    }

    /**
     * 修改用户
     *
     * @param emp
     */
    public int updateEmp(Emp emp){
        return empMapper.updateEmp(emp);
    }

    /**
     * 联表查询
     * @return
     */
    public List<Emp> findEmpAndDept(){
        return empMapper.findEmpAndDept();
    }
}
