package com.liuhy.order.bean;


import com.liuhy.product.bean.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Order {
    private Long id;//订单id
    private BigDecimal totalAmount;//总金额
    private Long userId;
    private String nickName;//昵称
    private String address;
    private List<Product> productList;//商品列表
}
