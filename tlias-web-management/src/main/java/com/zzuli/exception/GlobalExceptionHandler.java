package com.zzuli.exception;


import com.zzuli.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(Exception e) {
        log.error("程序出错了", e);
        return Result.error("出错了，请联系管理员！");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.error("程序出错啦", e);
        String message = e.getMessage();
        int index = message.indexOf("Duplicate entry");
        String key = message.substring(index);
        String[] s = key.split(" ");
        return Result.error(s[2] + "已存在！");
    }

    @ExceptionHandler(DeleteException.class)
    public Result handleDeleteException(DeleteException e) {
        return Result.error(e.getMessage());
    }

    @ExceptionHandler
    public Result handleIllegalArgumentException(IllegalArgumentException e) {
        return Result.error(e.getMessage());
    }
}
