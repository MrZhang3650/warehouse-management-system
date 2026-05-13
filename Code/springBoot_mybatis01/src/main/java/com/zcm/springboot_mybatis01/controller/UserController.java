package com.zcm.springboot_mybatis01.controller;

import com.zcm.springboot_mybatis01.domain.User;
import com.zcm.springboot_mybatis01.service.impl.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "用户管理⚪",description = "用户管理⚪")
@Controller
@RequestMapping("/user")
public class UserController {
    //依赖注入
    @Autowired
    private UserService userService;

    /**
     * 查询所有用户
     * @return
     */
    @Operation(summary = "查询所有用户",tags = {"用户管理"},description = "查询所有用户")
    @GetMapping("/index")
    public String findUserAll(Map<String,List> result){
        List<User> users = userService.findUserAll();
        result.put("users", users);
        return "index";
    }

    // 新增 REST API 方法（返回 JSON 数据）
    @GetMapping("/api/list")
    @ResponseBody // 关键注解，直接返回 JSON 而非视图
    public List<User> getUsers() {
        return userService.findUserAll();
    }

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
//    @GetMapping("/findByUserId")
//    public String findByUserId(@RequestParam("id") Integer id, Model model){
//        User user = userService.findByUserId(id);
//        model.addAttribute("users", user);
//        return "index";
//    }

    /**
     * 根据id查询用户
     * @param id
     * @return
     */
    @GetMapping("/api/{id}")
    @ResponseBody
    public User getUserById(@PathVariable Integer id) {
        return userService.findByUserId(id); // 确保 Service 层有这个方法
    }

    /**
     * 根据name删除用户
     * @param name
     * @return
     */
    @Operation(summary = "根据name删除用户",tags = {"用户管理"},description = "根据name删除用户")
    @GetMapping("/deleteUser/{name}")
    public String deleteUser(@PathVariable String name){
        userService.deleteUser(name);
        return "redirect:/user/index";
    }

    /**
     * 添加用户
     * @param user
     * @return
     */
    @Operation(summary = "添加用户",tags = {"用户管理"},description = "添加用户",parameters = {
            @Parameter(name = "user",description = "用户对象",required = true)
    })
    @PostMapping("/addUser")
    public String addUser(User user){
        userService.addUser(user);
        return "redirect:/user/index";
    }

    /**
     * 在修改页面根据id查询用户
     * @param model
     * @param id
     * @return
     */
    @Operation(summary = "在修改页面根据id查询用户",tags = {"用户管理"},description = "在修改页面根据id查询用户")
    @GetMapping("/updatePage/{id}")
    public String updatePage(Model model,@PathVariable int id){
        User users = userService.findByUserId(id);
        model.addAttribute("users",users);
        //表示跳转到modifie,html界面
        return "modifie";
    }

    /**
     * 修改用户
     * @param user
     * @return
     */
    @Operation(summary = "修改用户",tags = {"用户管理"},description = "修改用户",parameters = {
            @Parameter(name = "user",description = "用户对象",required = true)
    })
    @PutMapping("/updateUser")
    public String updateUser(User user){
        userService.updateUser(user);
        return "redirect:/user/index";
    }
    /**
     * 去到添加页面
     * @return
     */
    @Operation(summary = "去到添加页面",tags = {"用户管理"},description = "去到添加页面")
    @RequestMapping("/add")
    public String toAdd() {
        return "add";
    }
}
