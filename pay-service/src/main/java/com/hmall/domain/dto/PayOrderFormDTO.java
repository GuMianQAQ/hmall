package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@Builder
@ApiModel(description = "pay confirm form")
public class PayOrderFormDTO {
    @ApiModelProperty("pay order id")
    @NotNull(message = "id is required")
    private Long id;

    @ApiModelProperty("pay password")
    @NotNull(message = "password is required")
    private String pw;
}
