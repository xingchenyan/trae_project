package com.learn.ml.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.learn.ml.common.product.ProductEntity;

@FeignClient(name = "service-product")
public interface ProductClient {

    @GetMapping("/api/product/config")
    String getConfString();

    @PostMapping("/api/product/save")
    public ProductEntity save(@RequestBody ProductEntity product) ;

}
