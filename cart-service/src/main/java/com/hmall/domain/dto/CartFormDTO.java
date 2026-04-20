package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "cart form")
public class CartFormDTO {
    @ApiModelProperty("item id")
    private Long itemId;
    @ApiModelProperty("item name")
    private String name;
    @ApiModelProperty("item spec")
    private String spec;
    @ApiModelProperty("item price")
    private Integer price;
    @ApiModelProperty("item image")
    private String image;
}
