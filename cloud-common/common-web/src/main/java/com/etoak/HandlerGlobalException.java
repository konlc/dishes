package com.etoak;

import com.etoak.common.core.exception.ParamException;
import com.etoak.common.core.vo.ResultVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class HandlerGlobalException {

    /**
     * 处理 Java Bean 参数校验异常
     */
    @ExceptionHandler
    public ResultVO<Object> handler(MethodArgumentNotValidException ex) {
        log.error(ex.getMessage(), ex);

        // 没有通过校验的注解
        String msg = ex.getAllErrors().stream()
                // 只留下注解中的提示语
                .map(ObjectError::getDefaultMessage)
                // 拼接
                .collect(Collectors.joining(","));
        return ResultVO.failed(msg);
    }

    /**
     * 处理自定义异常
     */
    @ExceptionHandler
    public ResultVO<Object> handle(ParamException e) {
        log.error(e.getMessage(), e);
        return ResultVO.failed(e.getMessage());
    }

    /**
     * 请求方法错误 405
     */
    @ExceptionHandler
    public ResultVO<Object> handle(HttpRequestMethodNotSupportedException e) {
        log.error(e.getMessage(), e);
        return ResultVO.failed("请求方法错误！");
    }

    /**
     * 请求参数类型错误 415
     */
    @ExceptionHandler
    public ResultVO<Object> handle(HttpMediaTypeNotSupportedException e) {
        log.error(e.getMessage(), e);
        return ResultVO.failed("请求参数类型类型错误！");
    }

    /**
     * 系统异常
     */
    @ExceptionHandler
    public ResultVO<Object> handler(Exception e) {
        log.error(e.getMessage(), e);
        return ResultVO.failed();
    }
}
