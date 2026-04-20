package com.hmall.cart;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@MapperScan("com.hmall.mapper")
@LoadBalancerClient(name = "item-service", configuration = com.hmall.config.ItemLoadBalancerConfig.class)
@EnableFeignClients(basePackages = "com.hmall.api.client")
@SpringBootApplication(scanBasePackages = "com.hmall")
public class CartApplication {
    public static void main(String[] args) {
        SpringApplication.run(CartApplication.class, args);
    }
}
