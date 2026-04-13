package com.learn.ml.exception;

import org.springframework.stereotype.Component;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.alibaba.csp.sentinel.adapter.spring.webmvc_v6x.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import java.io.PrintWriter;

/**
 * 自定义Sentinel Block异常处理
 * 拦截Sentinel Block异常，返回自定义响应
 */
@Component
public class MyBlockExceptionHandler  implements BlockExceptionHandler {
    
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,String resourceName,BlockException e)  throws Exception {
        // 处理BlockException，例如返回自定义响应
        PrintWriter writer = response.getWriter();
        response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
        response.setContentType("text/plain;charset=UTF-8");
        // 实例化自定义异常处理类并赋值，然后通过writer写出json字符串
        // MyBlockException myBlockException = new MyBlockException();
        // myBlockException.setErrorCode(400);
        // myBlockException.setErrorMessage("Sentinel Block Exception");
        writer.write("json");
        writer.flush();
        writer.close();
        

    }

}
