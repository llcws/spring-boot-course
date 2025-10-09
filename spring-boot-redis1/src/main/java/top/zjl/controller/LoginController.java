package top.zjl.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import top.zjl.entity.LoginRequest;
import top.zjl.entity.LoginResponse;
import top.zjl.result.Result;
import top.zjl.service.LoginService;

@RestController
@AllArgsConstructor
public class LoginController {
    private final LoginService loginService;
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse=loginService.login(loginRequest);
        return Result.ok(loginResponse);
    }
}
