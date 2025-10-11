package top.zjl.enums;

public enum ErrorCode {
    // 通用错误
    SUCCESS(200, "成功"),
    FAIL(500, "失败"),
    // 图书相关错误
    BOOK_NOT_FOUND(1001, "图书不存在"),
    ISBN_DUPLICATE(1002, "ISBN重复"),
    STOCK_INSUFFICIENT(1003, "库存不足"),
    BOOK_ALREADY_DELETED(1004, "图书已被删除");

    private int code;
    private String message;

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
