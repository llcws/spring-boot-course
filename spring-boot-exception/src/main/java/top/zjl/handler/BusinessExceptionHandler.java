package top.zjl.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import top.zjl.common.Result;
import top.zjl.exception.BusinessException;

import javax.swing.*;
@Slf4j
@RestControllerAdvice
public class BusinessExceptionHandler {
    /**
     * 处理业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Spring> handlerBusinessException(BusinessException e)
    {
        return Result.error(e.getCode(),e.getMsg());
    }
    /**
     * 处理其他异常
     */
    @ExceptionHandler(Exception.class)
    public Result<Spring> handlerException(Exception e)
    {
        return Result.error(e.getMessage());
    }
}
