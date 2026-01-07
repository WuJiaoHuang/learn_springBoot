package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.exception.CustomException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//RestController表示它是一个对外提供接口的类,所有的数据都会通过json传递出去
@RestController
public class WebController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello wujiaohuang";
    }
    @GetMapping("/count")
    public Result count(){
        throw new CustomException("500","反正就是有异常");
    }
}
