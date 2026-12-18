package com.shaoyi.user.advice;


import com.shaoyi.common.exception.BlogException;
import com.shaoyi.common.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler
    public Result handlerException(Exception e){
        log.error("发生异常, e:", e);
        return Result.fail(e.getMessage());
    }

    @ExceptionHandler
    public Result handlerBlogException(BlogException e){
        log.error("发生异常, e:{}", e.getErrMsg());
        return Result.fail(e.getErrMsg());
    }

    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ExceptionHandler({MethodArgumentNotValidException.class})
    public Result handler(Exception e){
        List<String> errors = new ArrayList<>();
//        e.getAllErrors().forEach(error ->
//                errors.add(error.getDefaultMessage()));
        log.error("发生异常,参数校验失败", errors);
        return Result.fail("参数校验失败");
    }
}
