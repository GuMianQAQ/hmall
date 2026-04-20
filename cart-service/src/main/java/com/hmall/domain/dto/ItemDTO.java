package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "item dto")
public class ItemDTO {
    @ApiModelProperty("item id")
    private Long id;
    @ApiModelProperty("item name")
    private String name;
    @ApiModelProperty("item price")
    private Integer price;
    @ApiModelProperty("item stock")
    private Integer stock;
    @ApiModelProperty("item image")
    private String image;
    @ApiModelProperty("item category")
    private String category;
    @ApiModelProperty("item brand")
    private String brand;
    @ApiModelProperty("item spec")
    private String spec;
    @ApiModelProperty("item sold")
    private Integer sold;
    @ApiModelProperty("comment count")
    private Integer commentCount;
    @ApiModelProperty("is ad")
    private Boolean isAD;
    @ApiModelProperty("item status")
    private Integer status;
}
