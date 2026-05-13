package com.zcm.springboot_mybatis01.mapper;

import com.zcm.springboot_mybatis01.domain.Dept;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DeptMapper {
    //查询所有用户
    List<Dept> findAllDept();
    //根据id查询
    Dept findByDeptId(int id);
    //根据name删除用户
    int deleteDept(String name);
    //添加用户
    int addDept(Dept Dept);
    //修改用户
    int updateDept(Dept Dept);
}
