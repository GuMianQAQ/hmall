package com.hmall.common.domain;

import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.Min;

@Data
@ApiModel(description = "分页查询条件")
@Accessors(chain = true)
public class PageQuery {
    public static final Integer DEFAULT_PAGE_SIZE = 20;
    public static final Integer DEFAULT_PAGE_NUM = 1;

    @ApiModelProperty("页码")
    @Min(value = 1, message = "页码不能小于1")
    private Integer pageNo = DEFAULT_PAGE_NUM;

    @ApiModelProperty("每页条数")
    @Min(value = 1, message = "每页查询数量不能小于1")
    private Integer pageSize = DEFAULT_PAGE_SIZE;

    @ApiModelProperty("是否升序")
    private Boolean isAsc = true;

    @ApiModelProperty("排序字段")
    private String sortBy;

    public int from() {
        return (pageNo - 1) * pageSize;
    }

    public String toOrderBy() {
        if (StrUtil.isNotEmpty(sortBy)) {
            return sortBy + " " + (Boolean.TRUE.equals(isAsc) ? "asc" : "desc");
        }
        return null;
    }

    public String toOrderBy(String defaultSortBy, boolean defaultAsc) {
        if (StrUtil.isBlank(sortBy)) {
            sortBy = defaultSortBy;
            isAsc = defaultAsc;
        }
        return sortBy + " " + (Boolean.TRUE.equals(isAsc) ? "asc" : "desc");
    }

    public String toOrderByDefaultSortByCreateTimeDesc() {
        return toOrderBy("create_time", false);
    }
}