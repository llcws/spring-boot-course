package top.zjl.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author zjl
 */
@RestController
@RequestMapping
public class DrinkController {
    @RequestMapping("/drink")
    public String drink() {
        return "喝咖啡";
    }
}
