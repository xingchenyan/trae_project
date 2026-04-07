package com.learn.ml.service;

import com.learn.ml.common.product.ProductEntity;
import java.util.List;

public interface ProductService {
    ProductEntity getById(Long id);
    List<ProductEntity> getAll();
    ProductEntity save(ProductEntity product);
    ProductEntity update(Long id, ProductEntity product);
    void delete(Long id);
}
