package top.zjl.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author zjl
 */
@AllArgsConstructor
@Getter
public enum ErrorCode {
    PARAM_ERROR(400,"参数错误"),

    UNAUTHORIZED(401,"登录失效，请重新登录"),

    Not_FOUND(404,"未找到该资源"),

    NOT_FOUND(403,"权限不足"),

    METHOD_ERROR(405,"方法不允许"),

    SERVER_ERROR(500,"服务器异常，请重现在试");

    private int code;

    private String msg;

}
