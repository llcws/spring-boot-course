package top.zjl.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import top.zjl.common.Result;
import top.zjl.enums.ErrorCode;
import top.zjl.exception.BookBusinessException;
import top.zjl.exception.BusinessException;

import java.sql.SQLIntegrityConstraintViolationException;

@Slf4j
@RestControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler
    public Result<?> handleBookBusinessException(BookBusinessException e) {
        log.error("图书业务异常: {}", e.getMessage());
        // 添加空值检查
        if (e.getErrorCode() != null) {
            return Result.fail(e.getErrorCode().getCode(), e.getMessage());
        } else {
            return Result.fail(500, e.getMessage());
        }
    }

    @org.springframework.web.bind.annotation.ExceptionHandler
    public Result<?> handleBusinessException(BusinessException e) {
        log.error("业务异常: {}", e.getMessage());
        // 添加空值检查
        if (e.getErrorCode() != null) {
            return Result.fail(e.getErrorCode().getCode(), e.getMessage());
        } else {
            // 如果没有错误码，则返回默认的业务异常错误码
            return Result.fail(ErrorCode.FAIL.getCode(), e.getMessage());
        }
    }

    @org.springframework.web.bind.annotation.ExceptionHandler
    public Result<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        StringBuilder errorMsg = new StringBuilder("参数校验失败: ");
        for (FieldError fieldError : bindingResult.getFieldErrors()) {
            errorMsg.append(fieldError.getField())
                    .append("=")
                    .append(fieldError.getRejectedValue())
                    .append(", 原因: ")
                    .append(fieldError.getDefaultMessage())
                    .append("; ");
        }
        log.error(errorMsg.toString());
        return Result.fail(ErrorCode.FAIL.getCode(), errorMsg.toString());
    }

    @org.springframework.web.bind.annotation.ExceptionHandler
    public Result<?> handleSQLIntegrityConstraintViolationException(SQLIntegrityConstraintViolationException e) {
        String message = "数据库约束异常";
        if (e.getMessage().contains("Duplicate entry")) {
            message = "数据已存在，无法重复添加";
        }
        log.error("数据库异常: {}", e.getMessage());
        return Result.fail(ErrorCode.FAIL.getCode(), message);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler
    public Result<?> handleException(Exception e) {
        log.error("系统异常: ", e);
        return Result.fail(ErrorCode.FAIL.getCode(), "系统繁忙，请稍后再试");
    }
}
