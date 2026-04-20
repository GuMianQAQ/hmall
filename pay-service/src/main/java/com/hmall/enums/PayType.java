package com.hmall.enums;

import lombok.Getter;

@Getter
public enum PayType {
    JSAPI(1, "web"),
    MINI_APP(2, "mini app"),
    APP(3, "app"),
    NATIVE(4, "native"),
    BALANCE(5, "balance");

    private final int value;
    private final String desc;

    PayType(int value, String desc) {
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
