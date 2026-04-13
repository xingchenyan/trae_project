package com.learn.ml.controller;

import com.learn.ml.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;
import com.learn.ml.common.product.ProductEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RefreshScope
@RestController
@RequestMapping("/api/product")
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    @Value("${key}")
    private String key;

    @Value("${spring.datasource.url:default-value}")
    private String port;

    public ProductController() {
        log.info("========== ProductController 初始化 ==========");
        log.info("service-product.key = {}", key);
        log.info("spring.datasource.url = {}", port);
    }

    @Autowired
    private ProductService productService;

    @GetMapping("/config")
    public String getConfig() {
        log.info("读取配置: service-product.key = {}", key);
        log.info("读取配置: spring.datasource.url = {}", port);
        return "service-product.key = " + key + ", spring.datasource.url = " + port;
    }

    @GetMapping("/{id}")
    public ProductEntity getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @GetMapping("/list")
    public List<ProductEntity> getAll() {
        return productService.getAll();
    }

    @PostMapping("/save")
    public ProductEntity save(@RequestBody ProductEntity product) {
        return productService.save(product);
    }

    @PutMapping("/{id}")
    public ProductEntity update(@PathVariable Long id, @RequestBody ProductEntity product) {
        return productService.update(id, product);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        productService.delete(id);
        return "deleted";
    }
}
