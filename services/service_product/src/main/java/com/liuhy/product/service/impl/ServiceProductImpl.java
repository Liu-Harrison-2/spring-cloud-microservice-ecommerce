package com.liuhy.product.service.impl;

import com.liuhy.product.bean.Product;
import com.liuhy.product.service.ProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

@Service
public class ServiceProductImpl implements ProductService {
    @Override
    public Product getProductById(Long productId) {
        Product product = new Product();
        product.setId(productId);
        product.setProductName("iphone20 plus");
        product.setNum(10);
        product.setPrice(new BigDecimal(7999));

//
//       try {
//            TimeUnit.SECONDS.sleep(100);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

        return product;
    }
}
