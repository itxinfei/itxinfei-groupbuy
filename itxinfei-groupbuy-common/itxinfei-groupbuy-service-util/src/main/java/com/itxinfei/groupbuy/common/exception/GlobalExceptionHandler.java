package com.itxinfei.groupbuy.common.exception;

import com.itxinfei.groupbuy.common.result.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

//AOP 面向切面
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class) //异常处理器
    @ResponseBody  //返回json数据
    public Result error(Exception e) {
        log.error("捕获到未处理异常", e);
        return Result.fail(null);
    }

    //自定义异常处理
    @ExceptionHandler(ItxinfeiGroupbuyException.class)
    @ResponseBody
    public Result error(ItxinfeiGroupbuyException exception) {
        return Result.build(null,exception.getCode(),exception.getMessage());
    }
}
