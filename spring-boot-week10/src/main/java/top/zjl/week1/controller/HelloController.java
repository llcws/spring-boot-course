package top.zjl.week1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // 必须添加此注解，标记为REST接口控制器
public class HelloController {
    @GetMapping("/hello")
    public String hello() {
            return "hello World";
    }
}