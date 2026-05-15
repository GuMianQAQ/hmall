package com.hmall.config;

import com.hmall.api.mq.PayMqConstants;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TradeRabbitConfig {

    @Bean
    public DirectExchange payDirectExchange() {
        return new DirectExchange(PayMqConstants.PAY_DIRECT_EXCHANGE, true, false);
    }

    @Bean
    public Queue tradePaySuccessQueue() {
        return new Queue(PayMqConstants.TRADE_PAY_SUCCESS_QUEUE, true);
    }

    @Bean
    public Binding tradePaySuccessBinding(Queue tradePaySuccessQueue, DirectExchange payDirectExchange) {
        return BindingBuilder.bind(tradePaySuccessQueue)
                .to(payDirectExchange)
                .with(PayMqConstants.PAY_SUCCESS_ROUTING_KEY);
    }

    @Bean
    public TopicExchange tradeTopicExchange() {
        return new TopicExchange(PayMqConstants.TRADE_TOPIC_EXCHANGE, true, false);
    }

    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
