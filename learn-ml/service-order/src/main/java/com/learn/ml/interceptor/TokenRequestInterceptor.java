package com.learn.ml.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import java.util.UUID;

import org.springframework.stereotype.Component;

/**
 * Token 请求拦截器
 * 用于在每个请求中添加 Token 头，确保请求的合法性。
 */
@Component
public class TokenRequestInterceptor implements RequestInterceptor {
    
    // 拦截器实现：在每个请求中添加 Token 头
    @Override
    public void apply(RequestTemplate template) {
        System.out.println("TokenRequestInterceptor ...... start ");
        template.header("Token",  UUID.randomUUID().toString());
    }
}
