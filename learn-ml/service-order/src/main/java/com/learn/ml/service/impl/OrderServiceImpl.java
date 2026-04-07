
package com.learn.ml.service.impl;

import com.learn.ml.service.OrderService;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {

    @Override
    public String getOrder(String id) {
        return id;
    }
}   
 