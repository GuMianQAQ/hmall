package com.hmall.enums;

import lombok.Getter;

@Getter
public enum PayStatus {
    NOT_COMMIT(0, "not commit"),
    WAIT_BUYER_PAY(1, "wait buyer pay"),
    TRADE_CLOSED(2, "trade closed"),
    TRADE_SUCCESS(3, "trade success"),
    TRADE_FINISHED(3, "trade finished");

    private final int value;
    private final String desc;

    PayStatus(int value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    public boolean equalsValue(Integer value) {
        if (value == null) {
            return false;
        }
        return getValue() == value;
    }
}
