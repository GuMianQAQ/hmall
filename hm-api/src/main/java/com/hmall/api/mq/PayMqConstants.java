package com.hmall.api.mq;

public final class PayMqConstants {

    private PayMqConstants() {
    }

    public static final String PAY_DIRECT_EXCHANGE = "pay.direct";
    public static final String TRADE_PAY_SUCCESS_QUEUE = "trade.pay.success.queue";
    public static final String PAY_SUCCESS_ROUTING_KEY = "pay.success";

    public static final String TRADE_TOPIC_EXCHANGE = "trade.topic";
    public static final String CART_CLEAR_QUEUE = "cart.clear.queue";
    public static final String ORDER_CREATE_ROUTING_KEY = "order.create";
}
