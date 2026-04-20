package com.hmall.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@ApiModel(description = "cart view")
public class CartVO {
    @ApiModelProperty("cart id")
    private Long id;
    @ApiModelProperty("item id")
    private Long itemId;
    @ApiModelProperty("item num")
    private Integer num;
    @ApiModelProperty("item name")
    private String name;
    @ApiModelProperty("item spec")
    private String spec;
    @ApiModelProperty("item price")
    private Integer price;
    @ApiModelProperty("item latest price")
    private Integer newPrice;
    @ApiModelProperty("item latest status")
    private Integer status = 1;
    @ApiModelProperty("item latest stock")
    private Integer stock = 10;
    @ApiModelProperty("item image")
    private String image;
    @ApiModelProperty("create time")
    private LocalDateTime createTime;
}
