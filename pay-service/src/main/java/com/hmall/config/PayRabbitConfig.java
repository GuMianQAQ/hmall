package com.hmall.config;

import com.hmall.api.mq.PayMqConstants;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PayRabbitConfig {

    @Bean
    public DirectExchange payDirectExchange() {
        return new DirectExchange(PayMqConstants.PAY_DIRECT_EXCHANGE, true, false);
    }
}
