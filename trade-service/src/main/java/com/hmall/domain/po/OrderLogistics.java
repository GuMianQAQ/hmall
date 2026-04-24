package com.hmall.domain.po;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class OrderLogistics implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long orderId;
    private String logisticsNumber;
    private String logisticsCompany;
    private String contact;
    private String mobile;
    private String province;
    private String city;
    private String town;
    private String street;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
