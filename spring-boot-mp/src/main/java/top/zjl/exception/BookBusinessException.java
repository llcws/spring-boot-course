package top.zjl.exception;

import top.zjl.enums.ErrorCode;

public class BookBusinessException extends RuntimeException {
  private ErrorCode errorCode;

  public BookBusinessException(ErrorCode errorCode) {
    super(errorCode.getMessage());
    this.errorCode = errorCode;
  }

  public BookBusinessException(ErrorCode errorCode, String message) {
    super(message);
    this.errorCode = errorCode;
  }

  public ErrorCode getErrorCode() {
    return errorCode;
  }
}
