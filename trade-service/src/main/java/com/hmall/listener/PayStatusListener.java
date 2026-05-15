package com.hmall.listener;

import com.hmall.api.mq.PayMqConstants;
import com.hmall.service.IOrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PayStatusListener {

    private final IOrderService orderService;

    @RabbitListener(queues = PayMqConstants.TRADE_PAY_SUCCESS_QUEUE)
    public void listenPaySuccess(String orderId) {
        log.info("Received pay success message, orderId={}", orderId);
        orderService.markOrderPaySuccess(Long.valueOf(orderId));
    }
}
