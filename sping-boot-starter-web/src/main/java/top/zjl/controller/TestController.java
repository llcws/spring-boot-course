package top.zjl.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zjl
 */
@RestController
public class TestController {
    @GetMapping()
    public String test() {
        return "hello world";
    }
}
