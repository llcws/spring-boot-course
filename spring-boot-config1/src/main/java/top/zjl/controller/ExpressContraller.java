package top.zjl.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.zjl.enums.ExpressStatus;

/**
 * @author zjl
 */
@RestController
@RequestMapping("/express")
public class ExpressContraller {
    @GetMapping("/express/{status}")
    public String checkExpressStatus(@PathVariable("status") ExpressStatus status) {
        return "查询成功";
    }
}
