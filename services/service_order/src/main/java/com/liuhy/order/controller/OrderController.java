package com.liuhy.order.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.liuhy.order.bean.Order;
import com.liuhy.order.properties.OrderProperties;
import com.liuhy.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


//@RequestMapping("/api/order")
@RestController
public class OrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    OrderProperties orderProperties;

    @GetMapping("/readDb")
    public String read() {
        return "正在读取数据 ...";
    }

    @GetMapping("/writeDb")
    public String write() {
        return "正在写入数据 ...";
    }


    // 创建订单
    @GetMapping("/create")
    public Order createOrder(@RequestParam("productId") Long productId,
                            @RequestParam("userId") Long userId) {
        Order order = orderService.createOrder(productId, userId);
        return order;
    }

    // 秒杀创建订单
    @GetMapping("/seckill")
    @SentinelResource(value = "seckill-order", blockHandler = "seckillFallback")
    public Order seckill(@RequestParam("productId") Long productId,
                             @RequestParam("userId") Long userId) {

        Order order = orderService.createOrder(productId, userId);
        order.setId(Long.MAX_VALUE);
        return order;
    }

    public Order seckillFallback(Long productId,
                                 Long userId,
                                 BlockException exception) {
        System.out.println("seckkillFallback....");
        Order order = new Order();
        order.setId(productId);
        order.setUserId(userId);
        order.setAddress("异常信息："+exception.getClass());
        return order;
    }


    @GetMapping("/config")
    public String config(){
        return "order.timeout=" + orderProperties.getTimeout() +
                ": order.auto-confirm=" + orderProperties.getAutoConfirm() +
                "order.db-url=" + orderProperties.getDbUrl();
    }
}
