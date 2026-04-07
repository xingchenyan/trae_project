package com.learn.ml.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import com.learn.ml.service.OrderService;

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

    @GetMapping("/order/{id}")
    public String getOrder(@PathVariable("id") String id) {
        return orderService.getOrder(id);
    }
    
}
