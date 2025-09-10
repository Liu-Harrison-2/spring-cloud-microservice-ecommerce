package com.liuhy.order.exception;


import com.alibaba.csp.sentinel.adapter.spring.webmvc_v6x.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.liuhy.common.R;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;

@Component
public class MyBlockExceptionHandler  implements BlockExceptionHandler {


    private final ObjectMapper objectMapper;

    public MyBlockExceptionHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void handle(HttpServletRequest httpServletRequest,
                       HttpServletResponse httpServletResponse,
                       String s, BlockException e) throws Exception {
        httpServletResponse.setContentType("application/json;charset=utf-8");//设置内容类型

        PrintWriter out = httpServletResponse.getWriter();//获取响应输出流
        R error = R.error(500,s + " 被sentinel限制了，原因： " + e.getClass());//构建抛出异常信息响应体
        String json = objectMapper.writeValueAsString(error);//将异常信息序列化为json数据，并封装到字符串里

        out.write(json);//将 JSON 格式的限流错误信息写入 HTTP 响应体，最终返回给客户端。
        out.flush();//强制将缓冲区中的数据发送到客户端，确保响应立即生效。
        out.close();//释放与 PrintWriter 关联的所有资源（如内存缓冲区、网络连接），防止资源泄漏。
    }
}
