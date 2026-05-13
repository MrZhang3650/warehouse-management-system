package com.zcm.springboot_mybatis01.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "测试",description = "测试")
@Controller
public class HelloController {
    @Operation(summary = "hello页面", description = "测试")
    @RequestMapping("/hello")
    public String hello(){
        return "123";
    }
}
