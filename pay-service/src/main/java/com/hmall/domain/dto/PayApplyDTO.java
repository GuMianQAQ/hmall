package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
@Builder
@ApiModel(description = "pay apply form")
public class PayApplyDTO {
    @ApiModelProperty("biz order id")
    @NotNull(message = "biz order id is required")
    private Long bizOrderNo;

    @ApiModelProperty("pay amount")
    @Min(value = 1, message = "amount must be positive")
    private Integer amount;

    @ApiModelProperty("pay channel code")
    @NotNull(message = "pay channel code is required")
    private String payChannelCode;

    @ApiModelProperty("pay type")
    @NotNull(message = "pay type is required")
    private Integer payType;

    @ApiModelProperty("order info")
    @NotNull(message = "order info is required")
    private String orderInfo;
}
