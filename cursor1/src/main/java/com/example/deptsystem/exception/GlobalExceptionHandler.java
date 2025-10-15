package com.example.deptsystem.exception;

import com.example.deptsystem.dto.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    public Result<Void> handleValidation(Exception e) {
        String msg;
        if (e instanceof MethodArgumentNotValidException manv) {
            msg = manv.getBindingResult().getFieldErrors().stream()
                    .findFirst().map(err -> err.getField() + " " + err.getDefaultMessage())
                    .orElse("参数校验失败");
        } else if (e instanceof BindException be) {
            msg = be.getBindingResult().getFieldErrors().stream()
                    .findFirst().map(err -> err.getField() + " " + err.getDefaultMessage())
                    .orElse("参数绑定失败");
        } else {
            msg = "请求参数错误";
        }
        return Result.failure(msg);
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public Result<Void> handleDuplicate(DuplicateKeyException e) {
        return Result.failure(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public Result<Void> handleOther(Exception e) {
        return Result.failure(e.getMessage() == null ? "服务器内部错误" : e.getMessage());
    }
}


