package com.hmall.mapper;

import com.hmall.domain.po.Order;
import org.apache.ibatis.annotations.Param;

public interface OrderMapper {
    Order selectById(@Param("id") Long id);

    int insert(Order order);

    int updateById(Order order);
}