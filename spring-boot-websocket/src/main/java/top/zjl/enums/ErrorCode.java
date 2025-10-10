package top.zjl.enums;

public enum ErrorCode {
    // 通用错误码
    SUCCESS(0, "操作成功"),
    UNKNOWN_ERROR(1000, "未知错误"),
    PARAM_ERROR(1001, "参数错误"),
    SYSTEM_ERROR(1002, "系统错误"),
    
    // WebSocket相关错误码
    WEBSOCKET_CONNECT_ERROR(2001, "WebSocket连接失败"),
    WEBSOCKET_SEND_ERROR(2002, "WebSocket消息发送失败"),
    WEBSOCKET_CLOSE_ERROR(2003, "WebSocket连接关闭异常"),
    
    // 用户相关错误码
    USER_NOT_FOUND(3001, "用户不存在"),
    USER_AUTH_FAILED(3002, "用户认证失败"),
    USER_PERMISSION_DENIED(3003, "用户权限不足");
    
    private final int code;
    private final String message;
    
    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
    
    public int getCode() {
        return code;
    }
    
    public String getMessage() {
        return message;
    }
}
