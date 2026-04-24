package com.hmall.mapper;

import com.hmall.domain.po.Address;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface AddressMapper {
    Address selectById(@Param("id") Long id);

    List<Address> selectByUserId(@Param("userId") Long userId);
}
