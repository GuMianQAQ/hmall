package com.hmall.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel(description = "order view object")
public class OrderVO {
    @ApiModelProperty("order id")
    private Long id;
    @ApiModelProperty("total fee")
    private Integer totalFee;
    @ApiModelProperty("payment type")
    private Integer paymentType;
    @ApiModelProperty("user id")
    private Long userId;
    @ApiModelProperty("order status")
    private Integer status;
    @ApiModelProperty("create time")
    private LocalDateTime createTime;
    @ApiModelProperty("pay time")
    private LocalDateTime payTime;
    @ApiModelProperty("consign time")
    private LocalDateTime consignTime;
    @ApiModelProperty("end time")
    private LocalDateTime endTime;
    @ApiModelProperty("close time")
    private LocalDateTime closeTime;
    @ApiModelProperty("comment time")
    private LocalDateTime commentTime;
}
