package top.zjl.week1.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class HelloContorller {
    @GetMapping("/hello")
    public String getHello() {
        return "hello world";
    }
}
