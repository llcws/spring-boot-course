package top.zjl.week1.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SwitchController {
    //读取"开关状态"和"关闭提示语"
    @Value("${my.feature.helloSwitch}")
    private boolean isHelloEnabled;

    @Value("${my.feature.closeMsg}")
    private String closeMessage;

    @GetMapping("/switch1")
    public String switch1() {
        if (isHelloEnabled) {
            return "接口开放中！";
        } else {
            return closeMessage;
        }
    }
}