package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "address entity")
public class AddressDTO {
    @ApiModelProperty("id")
    private Long id;
    @ApiModelProperty("province")
    private String province;
    @ApiModelProperty("city")
    private String city;
    @ApiModelProperty("town")
    private String town;
    @ApiModelProperty("mobile")
    private String mobile;
    @ApiModelProperty("street")
    private String street;
    @ApiModelProperty("contact")
    private String contact;
    @ApiModelProperty("isDefault")
    private Integer isDefault;
    @ApiModelProperty("notes")
    private String notes;
}
