package com.liuhy.order.service.impl;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.liuhy.order.bean.Order;
import com.liuhy.order.feign.ProductFeignClient;
import com.liuhy.order.service.OrderService;
import com.liuhy.product.bean.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    DiscoveryClient discoveryClient;//直接服务发现
    @Autowired
    RestTemplate  restTemplate;
    @Autowired
    LoadBalancerClient loadBalancerClient;//负载均衡的服务发现

    @Autowired
    ProductFeignClient productFeignClient;//feign远程调用

    @SentinelResource(value = "createOrder",blockHandler = "createOrderFallback")
    @Override
    public Order createOrder(Long productId, Long userId) {
        // Product productFromLoadBalancer = getProductFromLoadBalancerById(productId);//负载均衡的服务发现

        //使用fegin完成远程调用
        Product product = productFeignClient.getProductById(productId);

        Order order = new Order();
        order.setUserId(userId);
        order.setId(productId);


        //总金额,商品的价格*商品购买的数量
        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
        order.setNickName("liuhy");
        order.setAddress("beijing");
        //查询订单的商品信息，模拟只有一个商品
        order.setProductList(Arrays.asList( product));
        return order;
    }

    //兜底回调
    public Order createOrderFallback(Long productId, Long userId, BlockException e){
        Order order = new Order();
        order.setId(0L);
        order.setNickName("未知用户");
        order.setAddress("异常信息： "+e.getClass());
        order.setProductList(null);
        order.setTotalAmount(new BigDecimal(0));
        order.setUserId(userId);
        return order;


    }


    //直接远程调用商品服务的实体类
    private Product getProductFromRemoteById(Long productId) {
        //1. 获取到商品服务所有的IP+port，getInstances()会根据微服务名称返回所有可用实例
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");

        ServiceInstance instance = instances.get(0);//拿到商品层的第一个实例

        //远程URL的地址，例如http://localhost:9000/product/4，用来获取商品的信息
        String url ="http://" + instance.getHost() + ":" + instance.getPort() + "/product/"+productId;
        log.info("远程请求:{}",url);

        //2. 给远程发送请求获取商品信息，
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    //负载均衡的远程调用实体类
    private Product getProductFromLoadBalancerById(Long productId) {
        ServiceInstance choose = loadBalancerClient.choose("service-product");
        String url ="http://" + choose.getHost() + ":" + choose.getPort() + "/product/"+productId;
        log.info("负载均衡远程请求:{}",url);

        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    //基于注解的负载均衡
    private Product getProductFromLoadBalancerAnnotationById(Long productId) {

        String url ="http://service-product/product/"+productId;
        log.info("注解式负载均衡远程请求:{}", url);

        //给远程发送请求：service-product会被动态替换
        Product product = restTemplate.getForObject(url, Product.class);
        return product;

    }
}
