package com.liuhy.order.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class XTokenRequestInterceptor implements RequestInterceptor {


    /*
    请求拦截器
    template为请求模板，通过RequestTemplate对象设置Header，Cookie等信息，将这些信息放在请求头中传递给服务端
    在方法里可以对template模板进行修改
     */

    @Override
    public void apply(RequestTemplate requestTemplate) {
        System.out.println("XTokenRequestInterceptor ...... ");
        requestTemplate.header("X-Token", "123456");

    }
}
