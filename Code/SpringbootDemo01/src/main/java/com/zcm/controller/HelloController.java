package com.zcm.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController//ResponseBody+@Controller
public class HelloController {

    @RequestMapping("/hello")
    public String hello(){
        return "hello123";
    }
}
