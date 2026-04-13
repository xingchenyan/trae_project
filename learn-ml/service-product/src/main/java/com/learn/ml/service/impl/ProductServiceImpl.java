package com.learn.ml.service.impl;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.learn.ml.common.product.ProductEntity;
import com.learn.ml.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductServiceImpl implements ProductService {

    private final Map<Long, ProductEntity> productMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProductServiceImpl() {
        ProductEntity p1 = new ProductEntity();
        productMap.put(1L, p1);

        ProductEntity p2 = new ProductEntity();
        productMap.put(2L, p2);
    }

    @Override
    public ProductEntity getById(Long id) {
        return productMap.get(id);
    }

    @Override
    public List<ProductEntity> getAll() {
        return new ArrayList<>(productMap.values());
    }

    @SentinelResource(value = "save")
    @Override
    public ProductEntity save(ProductEntity product) {
        Long id = idGenerator.getAndIncrement();
        product.setId(id);
        productMap.put(id, product);
        return product;
    }

    @Override
    public ProductEntity update(Long id, ProductEntity product) {
        if (productMap.containsKey(id)) {
            productMap.put(id, product);
            return product;
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        productMap.remove(id);
    }
}
