package com.hmall.config;

import com.hmall.api.mq.PayMqConstants;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CartRabbitConfig {

    @Bean
    public TopicExchange tradeTopicExchange() {
        return new TopicExchange(PayMqConstants.TRADE_TOPIC_EXCHANGE, true, false);
    }

    @Bean
    public Queue cartClearQueue() {
        return new Queue(PayMqConstants.CART_CLEAR_QUEUE, true);
    }

    @Bean
    public Binding cartClearBinding(Queue cartClearQueue, TopicExchange tradeTopicExchange) {
        return BindingBuilder.bind(cartClearQueue)
                .to(tradeTopicExchange)
                .with(PayMqConstants.ORDER_CREATE_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
