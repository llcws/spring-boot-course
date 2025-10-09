package top.zjl.entity;

import lombok.Data;

/**
 * @ClassName LoginRequest
 * @Description: TODO
 * @Author zjl
 * @Date 2021/5/19
 * @Version 1.0
 **/
@Data
public class LoginRequest {
    private String phone;
    private String code;
}
