package com.hmall.enums;

import cn.hutool.core.util.StrUtil;
import lombok.Getter;

@Getter
public enum PayChannel {
    wxPay("wechat"),
    aliPay("alipay"),
    balance("balance");

    private final String desc;

    PayChannel(String desc) {
        this.desc = desc;
    }

    public static String desc(String value) {
        if (StrUtil.isBlank(value)) {
            return "";
        }
        return PayChannel.valueOf(value).getDesc();
    }
}
