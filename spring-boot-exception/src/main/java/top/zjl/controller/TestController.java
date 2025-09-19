package top.zjl.controller;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import top.zjl.common.Result;
import top.zjl.entity.User; // 关键：导入自定义的User类
import top.zjl.service.ExceptionService;

/**
 * @author zjl
 */
@RestController
@RequestMapping("/test")
public class TestController {

    @Resource
    private ExceptionService exceptionService;

    @GetMapping("/{id}")
    public Result<String> getUserById(@PathVariable Integer id) {
        if (id == 0) {
            exceptionService.unAuthorizedError();
        } else if (id == 1) {
            exceptionService.systemError();
        } else {
            return Result.ok("查询成功");
        }
        return Result.ok("查询成功");
    }

    // 关键：参数类型改为自定义的User类
    @PostMapping("/user")
    public Result<?> addUser(@Valid @RequestBody User user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            // 返回第一个校验错误信息
            return Result.error(bindingResult.getAllErrors().get(0).getDefaultMessage());
        }
        // 正确返回自定义User对象（此时@Data生成的getter会生效）
        return Result.ok(user);
    }
}