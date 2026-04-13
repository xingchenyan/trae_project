package com.learn.ml.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import com.learn.ml.service.OrderService;
import com.learn.ml.client.ProductClient;
import com.learn.ml.common.product.ProductEntity;
import org.springframework.web.bind.annotation.PostMapping;

@RefreshScope
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @Value("${key}")
    private String key;

    @Value("${spring.datasource.url:default-value}")
    private String port;

    @Autowired
    private ProductClient productClient;

    public OrderController() {
        log.info("========== OrderController 初始化 ==========");
        log.info("service-order.key = {}", key);
        log.info("spring.datasource.url = {}", port);
    }

    @GetMapping("/config")
    public String getConfig() {
        log.info("读取配置: service-order.key = {}", key);
        log.info("读取配置: spring.datasource.url = {}", port);
        return "service-order.key = " + key + ", spring.datasource.url = " + port;
    }

    @GetMapping("/getProduct/config")
    public String getOrder() {
        return productClient.getConfString();
    }

    @GetMapping("/save")
    public ProductEntity save( ) {
        ProductEntity product = new ProductEntity();
        product.setTotalAmount("100.00");
        product.setUserId("123456");
        product.setNickName("张三");
        product.setAddress("北京市海淀区");
        product.setProductList("商品1,商品2,商品3");
        return productClient.save(product);
    }

    
}
