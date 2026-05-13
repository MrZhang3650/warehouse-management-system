package com.zcm.springboot_mybatis01.controller;

import com.zcm.springboot_mybatis01.domain.Dept;
import com.zcm.springboot_mybatis01.domain.Dept;
import com.zcm.springboot_mybatis01.service.impl.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class DeptController {
//    //依赖注入
//    @Autowired
//    private DeptService deptService;
//
//    /**
//     * 查询所有用户
//     * @return
//     */
//    @GetMapping("/index")
//    public String findAll(Map<String,List> result){
//        List<Dept> depts = deptService.findAll();
//        result.put("depts", depts);
//        return "index";
//    }
//
//    /**
//     * 根据id查询用户
//     * @param id
//     * @return
//     */
//    @GetMapping("/findById")
//    public String findById(@RequestParam("id") Integer id, Model model){
//        Dept dept = deptService.findById(id);
//        model.addAttribute("depts", dept);
//        return "index";
//    }
//
//    /**
//     * 根据name删除用户
//     * @param name
//     * @return
//     */
//    @GetMapping("/deleteDept/{name}")
//    public String deleteDept(@PathVariable String name){
//        deptService.deleteDept(name);
//        return "redirect:/index";
//    }
//
//    /**
//     * 添加用户
//     * @param dept
//     * @return
//     */
//    @PostMapping("/addDept")
//    public String addDept(Dept dept){
//        deptService.addDept(dept);
//        return "redirect:/index";
//    }
//
//    /**
//     * 在修改页面根据id查询用户
//     * @param model
//     * @param id
//     * @return
//     */
//    @GetMapping("/updatePage/{id}")
//    public String updatePage(Model model,@PathVariable int id){
//        Dept dept = deptService.findById(id);
//        model.addAttribute("dept",dept);
//        //表示跳转到modifie,html界面
//        return "modifie";
//    }
//
//    /**
//     * 修改用户
//     * @param dept
//     * @return
//     */
//    @PutMapping("/updateDept")
//    public String updateDept(Dept dept){
//        deptService.updateDept(dept);
//        return "redirect:/index";
//    }
//    /**
//     * 去到添加页面
//     * @return
//     */
//    @RequestMapping("/add")
//    public String toAdd() {
//        return "add";
//    }
}
