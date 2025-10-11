package top.zjl.service.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import top.zjl.cache.RedisCache;
import top.zjl.cache.RedisKeys;
import top.zjl.entity.LoginRequest;
import top.zjl.entity.LoginResponse;
import top.zjl.enums.ErrorCode;
import top.zjl.service.LoginService;
import top.zjl.utils.CommonUtils;

import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
public class LoginServiceImpl implements LoginService {
    private final RedisCache redisCache;
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        String phone = loginRequest.getPhone();
        String inputCode = loginRequest.getCode();

        // 1. 校验手机号格式
        if (!CommonUtils.checkPhone(phone)) {
            throw new RuntimeException(ErrorCode.PARAM_ERROR.getMsg());
        }

        // 2. 校验验证码是否为空
        if (inputCode == null || inputCode.trim().isEmpty()) {
            throw new RuntimeException("验证码不能为空");
        }

        // 3. 从 Redis 获取验证码
        String redisKey = RedisKeys.getSmsKey(phone);
        Object redisValue = redisCache.get(redisKey);

        // 4. 检查 Redis 中是否存在验证码
        if (redisValue == null) {
            throw new RuntimeException("验证码已过期或不存在");
        }
        String redisCode = redisValue.toString();

        // 5. 校验验证码是否正确
        if (!inputCode.equals(redisCode)) {
            throw new RuntimeException("验证码错误");
        }

        // 6. 验证通过，删除 Redis 中的验证码
        redisCache.delete(redisKey);

        // 7. 生成 token 并返回
        String token = generateToken(phone);
        log.info("用户{}登陆成功", phone);
        return new LoginResponse(token, phone);
    }
    private String generateToken(String phone){
        return UUID.randomUUID().toString().replace("-","")+phone.hashCode();
    }
}