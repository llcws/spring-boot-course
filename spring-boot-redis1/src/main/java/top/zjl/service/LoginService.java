package top.zjl.service;

import top.zjl.entity.LoginRequest;
import top.zjl.entity.LoginResponse;

public interface LoginService {
    LoginResponse login(LoginRequest request);
}
