package top.zjl.week1.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import top.zjl.week1.service.SmsService;

@RestController
public class SmsController {
    @Resource
    private SmsService smsService;

    @GetMapping("/sms")
    public String sendSms(String phone) {
        smsService.sendSms(phone);
        return "短信发送成功";
    }
}
