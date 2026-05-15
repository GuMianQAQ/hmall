package com.hmall.listener;

import com.hmall.api.dto.OrderCreateMessageDTO;
import com.hmall.api.dto.OrderDetailDTO;
import com.hmall.api.mq.PayMqConstants;
import com.hmall.common.utils.CollUtils;
import com.hmall.service.ICartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreateListener {

    private final ICartService cartService;

    @RabbitListener(queues = PayMqConstants.CART_CLEAR_QUEUE)
    public void listenOrderCreate(OrderCreateMessageDTO message) {
        if (message == null || message.getUserId() == null || CollUtils.isEmpty(message.getDetails())) {
            log.warn("Received invalid order create message: {}", message);
            return;
        }
        Set<Long> itemIds = message.getDetails().stream()
                .map(OrderDetailDTO::getItemId)
                .collect(Collectors.toSet());
        cartService.removeByUserIdAndItemIds(message.getUserId(), itemIds);
    }
}
