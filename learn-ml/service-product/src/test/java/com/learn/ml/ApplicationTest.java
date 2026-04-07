package com.learn.ml;

import com.alibaba.nacos.api.naming.pojo.Instance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.junit.jupiter.api.Test;

/**
 * 测试类 测试DiscoveryClient中获取服务列表
 */
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import org.springframework.cloud.client.ServiceInstance;



@SpringBootTest
public class ApplicationTest {

    @Autowired
    private DiscoveryClient discoveryClient;
    private Logger log = LoggerFactory.getLogger(ApplicationTest.class);
    @Test
    public void testDiscoveryClient() {
        for (String services : discoveryClient.getServices()) {
           log.info("Services: {}", services);
            System.out.println("服务列表：" + services);
            // 获取ip + 端口    
            List<ServiceInstance> instances = discoveryClient.getInstances(services);
            for (ServiceInstance instance : instances) {
                System.out.println("ip" + instance.getHost() + "端口" + instance.getPort());
            }

        }
    }

    
}
