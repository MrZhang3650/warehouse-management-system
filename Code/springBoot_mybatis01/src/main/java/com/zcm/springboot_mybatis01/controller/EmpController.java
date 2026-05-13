package com.zcm.springboot_mybatis01.controller;

import com.zcm.springboot_mybatis01.domain.Emp;
import com.zcm.springboot_mybatis01.service.impl.EmpService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "Emp表用户管理",description = "Emp表用户管理")
@Controller
@RequestMapping("/emp")
public class EmpController {
    //依赖注入
    @Autowired
    private EmpService empService;

    /**
     * 查询所有用户
     * @return
     */
    @Operation(summary = "查询所有Emp表用户",tags = {"Emp表用户管理"},description = "查询所有Emp表用户")
    @GetMapping("/indexEmp")
    public String findAllEmp(Map<String,List> result){
        List<Emp> emps = empService.findAllEmp();
        result.put("emps", emps);
        return "index";
    }

    // 新增 REST API 方法（返回 JSON 数据）
    @Operation(summary = "查询所有用户",tags = {"Emp表用户管理"},description = "查询所有用户")
    @GetMapping("/api/list")
    @ResponseBody // 关键注解，直接返回 JSON 而非视图
    public List<Emp> findEmpAndDept() {
        return empService.findEmpAndDept();
    }
    /**
     * 根据id查询用户
     * @param id
     * @return
     */
//    @GetMapping("/api/{id}")
//    public String findByEmpId(@RequestParam("id") Integer id, Model model){
//        Emp emp = empService.findByEmpId(id);
//        model.addAttribute("Emps", emp);
//        return "index";
//    }
    @Operation(summary = "根据id查询Emp表用户",tags = {"Emp表用户管理"},description = "根据id查询Emp表用户")
    @GetMapping("/api/{id}")
    @ResponseBody
    public Emp getEmpById(@PathVariable Integer id) {
        return empService.findByEmpId(id); // 确保 Service 层有这个方法
    }

    /**
     * 根据name删除用户
     * @param name
     * @return
     */
    @Operation(summary = "根据name删除Emp表用户",tags = {"Emp表用户管理"},description = "根据name删除Emp表用户")
    @GetMapping("/deleteEmp/{name}")
    public String deleteEmp(@PathVariable String name){
        empService.deleteEmp(name);
        return "redirect:/user/index";
    }

    /**
     * 添加用户
     * @param emp
     * @return
     */
    @Operation(summary = "添加Emp表用户",tags = {"Emp表用户管理"},description = "添加Emp表用户")
    @PostMapping("/addEmp")
    public String addEmp(Emp emp){
        empService.addEmp(emp);
        return "redirect:/user/index";
    }

    /**
     * 在修改页面根据id查询用户
     * @param model
     * @param id
     * @return
     */
    @Operation(summary = "根据id查询Emp表用户",tags = {"Emp表用户管理"},description = "根据id查询Emp表用户")
    @GetMapping("/updateEmpPage/{id}")
    public String updatePage(Model model,@PathVariable int id){
        Emp emp = empService.findByEmpId(id);
        model.addAttribute("emps",emp);
        //表示跳转到modifieEmp,html界面
        return "modifieEmp";
    }

    /**
     * 修改用户
     * @param emp
     * @return
     */
    @Operation(summary = "修改Emp表用户",tags = {"Emp表用户管理"},description = "修改Emp表用户")
    @PutMapping("/updateEmp")
    public String updateEmp(Emp emp){
        empService.updateEmp(emp);
        return "redirect:/user/index";
    }
    /**
     * 去到添加页面
     * @return
     */
    @RequestMapping("/addEmp")
    public String toAdd() {
        return "addEmp";
    }

    /**
     * 联表查询
     * @return
     */
    @GetMapping("/findEmpAndDept")
    public String findEmpAndDept(Map<String,List> result){
        List<Emp> emps = empService.findEmpAndDept();
        result.put("emps", emps);
        return "/emp/index";
    }
}
