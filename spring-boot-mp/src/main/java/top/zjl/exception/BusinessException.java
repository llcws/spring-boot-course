package top.zjl.exception;

import top.zjl.enums.ErrorCode;

public class BusinessException extends RuntimeException {
    private ErrorCode errorCode;
    // 原有接收ErrorCode的构造方法
    public BusinessException(ErrorCode errorCode) {
        this.errorCode = errorCode;
    }
    // 新增接收String错误信息的构造方法
    public BusinessException(String message) {
        super(message);
    }
    // 还有可能需要的接收ErrorCode和String的构造方法等
    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
