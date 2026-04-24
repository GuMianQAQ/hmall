package com.hmall.domain.po;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class Address implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private Long userId;
    private String province;
    private String city;
    private String town;
    private String mobile;
    private String street;
    private String contact;
    private Integer isDefault;
    private String notes;
}
