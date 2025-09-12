package top.zjl.controller;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.zjl.common.ApiResponse;
import top.zjl.enums.ResultStatus;
import top.zjl.service.MailService;

/**
 * @author zjl
 */
@RestController
@RequestMapping("/mail")
public class MailColltroller {
    @Resource
    private MailService mailService;
    @RequestMapping("/simple")
    public ResponseEntity<ApiResponse<ResultStatus>> sendSimpleMail(@Valid @RequestBody Mail mail){
        ResultStatus rs=mailService.sendSimpleMail(mail);
        if(rs==ResultStatus.SUCCESS){
            return ResponseEntity.ok(ApiResponse.success("发送成功",rs));
        }else{
            return ResponseEntity.badRequest().body(ApiResponse.error("发送失败"));
        }
    }

}
