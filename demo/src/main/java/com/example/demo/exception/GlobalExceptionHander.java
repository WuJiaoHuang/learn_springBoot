package com.example.demo.exception;


import com.example.demo.common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;


//控制器增强注解，括号里的内容表示需要处理的包，如果不标明会处理所有Controller的异常
@ControllerAdvice("com.example.demo.controller")
public class GlobalExceptionHander {

    //异常注释器注解
    //Exception.class表示捕获左右异常的类型
    //也可指定特定异常，比如@ExceptionHandler(NullPointerException.class)
    @ExceptionHandler(Exception.class)

    //将方法的返回值转换为json格式返回给前端
    @ResponseBody
    public Result error(CustomException e){
        //当Controller抛出异常时，这个方法会被调用
        e.printStackTrace();
        return Result.error(e.getCode(),e.getMsg());
    }
}
