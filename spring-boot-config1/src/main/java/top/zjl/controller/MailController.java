package top.zjl.controller;

import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.zjl.common.ApiResponse;
import top.zjl.enums.ResultStatus;
import top.zjl.model.Mail; // 改为自定义的Mail类
import top.zjl.service.MailService;

/**
 * @author zjl
 */
@RestController
@RequestMapping("/mail")
public class MailController { // 修正类名拼写
    @Resource
    private MailService mailService;

    @RequestMapping("/simple")
    public ResponseEntity<ApiResponse<ResultStatus>> sendSimpleMail(@RequestBody Mail mail){ // 移除@Valid，使用自定义Mail类
        ResultStatus rs = mailService.sendSimpleMail(mail);
        if(rs == ResultStatus.SUCCESS){
            return ResponseEntity.ok(ApiResponse.success("发送成功", rs));
        }else{
            return ResponseEntity.badRequest().body(ApiResponse.error("发送失败"));
        }
    }
    @RequestMapping("/html")
    public ResponseEntity<ApiResponse<ResultStatus>> sendHtmlMail(@RequestBody Mail mail){
        ResultStatus rs = mailService.sendSimpleMail(mail);
        return rs==ResultStatus.SUCCESS?
                ResponseEntity.ok(ApiResponse.success("发送成功",rs)):
                ResponseEntity.badRequest().body(ApiResponse.error("发送失败"));
    }
}
