package com.liuhy.order.service;

import com.liuhy.order.bean.Order;

public interface OrderService {

    Order createOrder(Long productId, Long userId);
}
