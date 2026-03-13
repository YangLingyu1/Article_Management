package com.lingyu.exception;

import com.lingyu.pojo.Result;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice//定义全局异常处理器
public class GlobalExceptionHandler {
    @ExceptionHandler//全局异常处理器
    public Result handleException(Exception e){
    e.printStackTrace();
    return  Result.error(StringUtils.hasLength(e.getMessage())?(e.getMessage()):"操作失败");
    }
}
