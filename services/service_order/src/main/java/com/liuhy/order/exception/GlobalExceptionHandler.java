package com.liuhy.order.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//@ControllerAdvice// 全局异常处理
//@ResponseBody// 返回json数据

@RestControllerAdvice// 全局异常处理器，既能全局异常处理又能返回json数据
public class GlobalExceptionHandler {
//
//    @ExceptionHandler(Throwable.class)//ExceptionHandler用来指定处理的异常，Throwable.class代表处理所有异常
//    public String error(Throwable e){
//        /*
//
//
//
//        编写抛出异常的方法逻辑，返回json数据
//
//
//
//
//         */
//        return null;
//    }

}
