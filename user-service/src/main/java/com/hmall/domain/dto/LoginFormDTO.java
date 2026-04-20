package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel(description = "login form")
public class LoginFormDTO {
    @ApiModelProperty(value = "username", required = true)
    @NotNull(message = "username is required")
    private String username;

    @NotNull(message = "password is required")
    @ApiModelProperty(value = "password", required = true)
    private String password;

    @ApiModelProperty(value = "remember me")
    private Boolean rememberMe = false;
}
